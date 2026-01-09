package lv.venta.service.impl;

import jakarta.transaction.Transactional;
import lv.venta.model.*;
import lv.venta.repo.*;
import lv.venta.service.ILeaveApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class LeaveApplicationService implements ILeaveApplicationService {

    @Autowired
    private ILeaveApplicationRepo leaveApplicationRepo;

    @Autowired
    private ILeaveApplicationApprovalRepo leaveApplicationApprovalRepo;

    @Autowired
    private ISBLeaveApplicationApprovalRepo sbLeaveApplicationApprovalRepo;

    @Autowired
    private IProjectEmployeeRepo projectEmployeeRepo;

    @Autowired
    private IScienceBaseElectionRepo scienceBaseElectionRepo;

    @Autowired
    private IProjectLeaveCalculationRepo projectLeaveCalculationRepo;

    @Autowired
    private ISBLeaveCalculationRepo sbLeaveCalculationRepo;

    @Autowired
    private IProjectLeaveOrderRepo projectLeaveOrderRepo;

    @Autowired
    private ISBLeaveOrderRepo sbLeaveOrderRepo;

    @Override
    @Transactional
    public void create(LocalDate leaveStartDate, LocalDate leaveEndDate, LocalDate applicationDate,
                       Boolean isApprovedByAll, Employee employee, Status status) throws Exception {

        if (leaveStartDate == null || leaveEndDate == null || applicationDate == null || isApprovedByAll == null) {
            throw new Exception("Ievades parametri nevar būt tukši.");
        }

        if (hasOverlappingLeave(employee.getIdEmployee(), leaveStartDate, leaveEndDate)) {
            throw new Exception("Jaunais iesniegums pārklājas ar citu esošu iesniegumu.");
        }

        validateYearlyLeaveLimit(employee, leaveStartDate, leaveEndDate);

        if (!leaveApplicationRepo.existsByLeaveStartDateAndLeaveEndDateAndEmployee(leaveStartDate, leaveEndDate,
                employee)) {

            LeaveApplication newLeaveApplication = new LeaveApplication(leaveStartDate, leaveEndDate, applicationDate
                    , false, employee, Status.SUBMITTED, false);

            leaveApplicationRepo.save(newLeaveApplication);

            List<ProjectEmployee> projectEmployees =
                    projectEmployeeRepo.findByEmployee_IdEmployee(employee.getIdEmployee());

            for (ProjectEmployee projectEmployee : projectEmployees) {

                int approverId = projectEmployee.getProject().getLeaveApprover().getIdEmployee();

                if (leaveApplicationApprovalRepo.findByLeaveApplication_IdLeaveApplicationAndApprover_IdEmployee(newLeaveApplication.getIdLeaveApplication(), approverId).isPresent()) {
                    continue;
                }

                LeaveApplicationApproval approval = new LeaveApplicationApproval();
                approval.setLeaveApplication(newLeaveApplication);
                approval.setApprover(projectEmployee.getProject().getLeaveApprover());
                approval.setProjectEmployee(projectEmployee);
                approval.setApproved(false);
                approval.setApprovalDate(null);
                approval.setRejectionReason(null);

                leaveApplicationApprovalRepo.save(approval);
            }

            List<ScienceBaseElection> elections =
                    scienceBaseElectionRepo.findByEmployee_IdEmployee(employee.getIdEmployee());

            for (ScienceBaseElection scienceBaseElection : elections) {

                int approverId = scienceBaseElection.getScienceBase().getApprover().getIdEmployee();

                if (sbLeaveApplicationApprovalRepo.findByLeaveApplication_IdLeaveApplicationAndApprover_IdEmployee(newLeaveApplication.getIdLeaveApplication(), approverId).isPresent()) {
                    continue;
                }

                SBLeaveApplicationApproval approval = new SBLeaveApplicationApproval();
                approval.setLeaveApplication(newLeaveApplication);
                approval.setApprover(scienceBaseElection.getScienceBase().getApprover());
                approval.setScienceBaseElection(scienceBaseElection);
                approval.setApproved(false);
                approval.setApprovalDate(null);
                approval.setRejectionReason(null);

                sbLeaveApplicationApprovalRepo.save(approval);
            }

            newLeaveApplication.setStatus(Status.PENDING_APPROVAL);
            leaveApplicationRepo.save(newLeaveApplication);

        } else {
            throw new Exception("Šāds iesniegums jau eksistē.");
        }
    }


    @Override
    public LeaveApplication retrieveById(int idLeaveApplication) throws Exception {

        if (idLeaveApplication < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }

        LeaveApplication lApp = leaveApplicationRepo.findById(idLeaveApplication).get();
        if (lApp.isDeleted()) {
            throw new Exception("Leave Application with given id has been deleted");
        }

        Employee emp = lApp.getEmployee();
        if (emp != null && emp.isDeleted()) {
            Employee fakeEmp = new Employee();
            fakeEmp.setName("N/A");
            fakeEmp.setSurname("N/A");
            lApp.setEmployee(fakeEmp);
        }

        return lApp;
    }

    @Override
    public List<LeaveApplication> retrieveAll() throws Exception {
        ArrayList<LeaveApplication> lApp = new ArrayList<>(leaveApplicationRepo.findByDeletedFalse());
        if (lApp.isEmpty()) {
            throw new Exception("Datubāzē nav neviena iesnieguma.");
        }

        for (LeaveApplication leaveApp : lApp) {
            Employee emp = leaveApp.getEmployee();
            if (emp != null && emp.isDeleted()) {
                Employee fakeEmp = new Employee();
                fakeEmp.setName("N/A");
                fakeEmp.setSurname("N/A");
                leaveApp.setEmployee(fakeEmp);
            }
        }

        return lApp;
    }

    @Override
    public void updateById(int idLeaveApplication, LocalDate leaveStartDate, LocalDate leaveEndDate) throws Exception {
        LeaveApplication leaveApplication = retrieveById(idLeaveApplication);

        leaveApplication.setLeaveStartDate(leaveStartDate);
        leaveApplication.setLeaveEndDate(leaveEndDate);
        leaveApplication.setApplicationDate(LocalDate.now());

        //TODO status

        leaveApplicationRepo.save(leaveApplication);

    }

    @Override
    public void deleteById(int idLeaveApplication) throws Exception {

        if (idLeaveApplication < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }

        LeaveApplication leaveApplication = retrieveById(idLeaveApplication);

        leaveApplication.setDeleted(true);

        leaveApplicationRepo.save(leaveApplication);
    }

    @Override
    @Transactional
    public void approveLeaveApplication(int leaveApplicationId, int approverId, boolean approved,
                                        String rejectionReason) throws Exception {

        if (approved) {
            rejectionReason = null;
        }

        LeaveApplication leaveApplication =
                leaveApplicationRepo.findById(leaveApplicationId).orElseThrow(() -> new Exception("Iesniegums nav " + "atrasts"));

        boolean found = false;

        Optional<LeaveApplicationApproval> projectApproval =
                leaveApplicationApprovalRepo.findByLeaveApplication_IdLeaveApplicationAndApprover_IdEmployee(leaveApplicationId, approverId);

        if (projectApproval.isPresent()) {
            LeaveApplicationApproval approval = projectApproval.get();
            approval.setApproved(approved);
            approval.setRejectionReason(rejectionReason);
            approval.setApprovalDate(LocalDate.now());
            leaveApplicationApprovalRepo.save(approval);
            found = true;

            if (!approved) {
                leaveApplication.setStatus(Status.REJECTED);
                leaveApplication.setApprovedByAll(false);
                leaveApplicationRepo.save(leaveApplication);
                return;
            }
        }

        Optional<SBLeaveApplicationApproval> sbApproval =
                sbLeaveApplicationApprovalRepo.findByLeaveApplication_IdLeaveApplicationAndApprover_IdEmployee(leaveApplicationId, approverId);

        if (sbApproval.isPresent()) {
            SBLeaveApplicationApproval approval = sbApproval.get();
            approval.setApproved(approved);
            approval.setRejectionReason(rejectionReason);
            approval.setApprovalDate(LocalDate.now());
            sbLeaveApplicationApprovalRepo.save(approval);
            found = true;

            if (!approved) {
                leaveApplication.setStatus(Status.REJECTED);
                leaveApplication.setApprovedByAll(false);
                leaveApplicationRepo.save(leaveApplication);
                return;
            }
        }

        if (!found) {
            throw new Exception("Saskaņojums nav atrasts");
        }

        updateIsApprovedByAll(leaveApplication);

        if (leaveApplication.isApprovedByAll()) {

            boolean projectOrdersExist =
                    projectLeaveOrderRepo.existsByProjectEmployee_Employee_IdEmployee(leaveApplication.getEmployee().getIdEmployee());

            boolean sbOrdersExist =
                    sbLeaveOrderRepo.existsByScienceBaseElection_Employee_IdEmployee(leaveApplication.getEmployee().getIdEmployee());

            if (!projectOrdersExist && !sbOrdersExist) {
                createLeaveOrdersFromApprovedApplication(leaveApplicationId);
            }
        }

    }


    private void updateIsApprovedByAll(LeaveApplication leaveApplication) {

        boolean hasPendingProject =
                leaveApplicationApprovalRepo.existsByLeaveApplicationAndApprovalDateIsNull(leaveApplication);

        boolean hasPendingSB =
                sbLeaveApplicationApprovalRepo.existsByLeaveApplicationAndApprovalDateIsNull(leaveApplication);

        if (!hasPendingProject && !hasPendingSB) {
            leaveApplication.setApprovedByAll(true);
            leaveApplication.setStatus(Status.APPROVED);
            leaveApplicationRepo.save(leaveApplication);
        }
    }

    private boolean hasOverlappingLeave(int employeeId, LocalDate start, LocalDate end) {

        List<LeaveApplication> existing = leaveApplicationRepo.findByEmployee_IdEmployeeAndDeletedFalse(employeeId);

        for (LeaveApplication leaveApplication : existing) {

            if (!start.isAfter(leaveApplication.getLeaveEndDate()) && !end.isBefore(leaveApplication.getLeaveStartDate())) {
                return true;
            }
        }
        return false;
    }


    @Transactional
    @Override
    public void createLeaveOrdersFromApprovedApplication(int leaveApplicationId) throws Exception {

        LeaveApplication leaveApplication =
                leaveApplicationRepo.findById(leaveApplicationId).orElseThrow(() -> new Exception("Iesniegums nav " + "atrasts"));

        if (!leaveApplication.isApprovedByAll()) {
            throw new Exception("Iesniegums nav pilnībā apstiprināts");
        }

        Employee employee = leaveApplication.getEmployee();
        LocalDate leaveStartDate = leaveApplication.getLeaveStartDate();
        LocalDate leaveEndDate = leaveApplication.getLeaveEndDate();

        float requestedLeaveDays = ChronoUnit.DAYS.between(leaveStartDate, leaveEndDate) + 1f;

        if (requestedLeaveDays <= 0) {
            throw new Exception("Nederīgs atvaļinājuma dienu skaits");
        }

        int year = leaveStartDate.getYear();
        LocalDate yearStart = LocalDate.of(year, 1, 1);
        LocalDate yearEnd = LocalDate.of(year, 12, 31);

        float usedProjectDays = 0f;
        float usedScienceBaseDays = 0f;

        List<ProjectLeaveOrder> projectOrdersThisYear =
                projectLeaveOrderRepo.findByProjectEmployee_Employee_IdEmployeeAndDeletedFalseAndPeriodStartDateLessThanEqualAndPeriodEndDateGreaterThanEqual(employee.getIdEmployee(), yearEnd, yearStart);


        for (ProjectLeaveOrder order : projectOrdersThisYear) {
            usedProjectDays += order.getLeaveDays();
        }

        List<SBLeaveOrder> scienceBaseOrdersThisYear =
                sbLeaveOrderRepo.findByScienceBaseElection_Employee_IdEmployeeAndDeletedFalseAndPeriodStartDateLessThanEqualAndPeriodEndDateGreaterThanEqual(employee.getIdEmployee(), yearEnd, yearStart);

        for (SBLeaveOrder order : scienceBaseOrdersThisYear) {
            usedScienceBaseDays += order.getLeaveDays();
        }

        float projectLeaveToDeduct = requestedLeaveDays;

        List<ProjectEmployee> projectEmployees =
                projectEmployeeRepo.findByEmployee_IdEmployee(employee.getIdEmployee());

        for (ProjectEmployee projectEmployee : projectEmployees) {
            if (projectLeaveToDeduct <= 0) break;

            ProjectLeaveCalculation projectLeaveCalculation =
                    projectLeaveCalculationRepo.findByProjectEmployee(projectEmployee).orElseThrow(() -> new Exception("Projekta atvaļinājuma aprēķins nav atrasts"));

            float available = projectLeaveCalculation.getRemainingLeaveDays();
            float used = Math.min(available, projectLeaveToDeduct);

            if (used > 0) {
                projectLeaveOrderRepo.save(new ProjectLeaveOrder(generateOrderNr(), LocalDate.now(), used,
                        leaveStartDate, leaveEndDate, projectEmployee, false));

                projectLeaveCalculation.setRemainingLeaveDays(available - used);
                projectLeaveCalculationRepo.save(projectLeaveCalculation);

                projectLeaveToDeduct -= used;
            }
        }

        float scienceBaseLeaveToDeduct = requestedLeaveDays;

        List<ScienceBaseElection> scienceBaseElections =
                scienceBaseElectionRepo.findByEmployee_IdEmployee(employee.getIdEmployee());

        for (ScienceBaseElection scienceBaseElection : scienceBaseElections) {
            if (scienceBaseLeaveToDeduct <= 0) break;

            SBLeaveCalculation sbLeaveCalculation =
                    sbLeaveCalculationRepo.findByScienceBaseElection(scienceBaseElection).orElseThrow(() -> new Exception("Zinātnes bāzes atvaļinājuma aprēķins nav atrasts"));

            float available = sbLeaveCalculation.getRemainingLeaveDays();
            float used = Math.min(available, scienceBaseLeaveToDeduct);

            if (used > 0) {
                sbLeaveOrderRepo.save(new SBLeaveOrder(generateOrderNr(), LocalDate.now(), used, leaveStartDate,
                        leaveEndDate, scienceBaseElection, false));

                sbLeaveCalculation.setRemainingLeaveDays(available - used);
                sbLeaveCalculationRepo.save(sbLeaveCalculation);

                scienceBaseLeaveToDeduct -= used;
            }
        }

        if (projectLeaveToDeduct > 0 && scienceBaseLeaveToDeduct > 0) {
            throw new Exception("Nav pietiekami daudz atvaļinājuma dienu");
        }
    }

    private String generateOrderNr() {
        Random random = new Random();
        int number = random.nextInt(900000) + 100000; // 6 digits
        return String.valueOf(number);
    }

    private void validateYearlyLeaveLimit(Employee employee, LocalDate leaveStartDate, LocalDate leaveEndDate) throws Exception {

        float requestedLeaveDays = ChronoUnit.DAYS.between(leaveStartDate, leaveEndDate) + 1f;

        if (requestedLeaveDays <= 0) {
            throw new Exception("Nederīgs atvaļinājuma dienu skaits");
        }

        int year = leaveStartDate.getYear();
        LocalDate yearStart = LocalDate.of(year, 1, 1);
        LocalDate yearEnd = LocalDate.of(year, 12, 31);

        float usedProjectDays = 0f;
        float usedScienceBaseDays = 0f;

        List<ProjectLeaveOrder> projectOrders =
                projectLeaveOrderRepo.findByProjectEmployee_Employee_IdEmployeeAndDeletedFalseAndPeriodStartDateLessThanEqualAndPeriodEndDateGreaterThanEqual(employee.getIdEmployee(), yearEnd, yearStart);

        for (ProjectLeaveOrder order : projectOrders) {
            usedProjectDays += order.getLeaveDays();
        }

        List<SBLeaveOrder> sbOrders =
                sbLeaveOrderRepo.findByScienceBaseElection_Employee_IdEmployeeAndDeletedFalseAndPeriodStartDateLessThanEqualAndPeriodEndDateGreaterThanEqual(employee.getIdEmployee(), yearEnd, yearStart);

        for (SBLeaveOrder order : sbOrders) {
            usedScienceBaseDays += order.getLeaveDays();
        }

        boolean hasScienceBaseElection = scienceBaseElectionRepo.existsByEmployee_IdEmployee(employee.getIdEmployee());

        float maxAllowedDays = hasScienceBaseElection ? 56f : 28f;

        if (usedProjectDays + usedScienceBaseDays + requestedLeaveDays > maxAllowedDays) {
            throw new Exception("Pārsniegts maksimālais atvaļinājuma dienu limits gadā");
        }
    }

}
