package lv.venta.service.impl;

import jakarta.transaction.Transactional;
import lv.venta.model.*;
import lv.venta.repo.*;
import lv.venta.service.DocumentService;
import lv.venta.service.IAccountantCalendarDayService;
import lv.venta.service.ILeaveApplicationService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class LeaveApplicationService implements ILeaveApplicationService {

    private final ILeaveApplicationRepo leaveApplicationRepo;
    private final ILeaveApplicationApprovalRepo leaveApplicationApprovalRepo;
    private final ISBLeaveApplicationApprovalRepo sbLeaveApplicationApprovalRepo;
    private final IProjectEmployeeRepo projectEmployeeRepo;
    private final IScienceBaseElectionRepo scienceBaseElectionRepo;
    private final IProjectLeaveCalculationRepo projectLeaveCalculationRepo;
    private final ISBLeaveCalculationRepo sbLeaveCalculationRepo;
    private final IProjectLeaveOrderRepo projectLeaveOrderRepo;
    private final ISBLeaveOrderRepo sbLeaveOrderRepo;
    private final IAccountantCalendarDayService calendarDayService;
    private final DocumentService documentService;
    private final EmailSendingServiceImpl emailService;

    public LeaveApplicationService(
            ILeaveApplicationRepo leaveApplicationRepo,
            ILeaveApplicationApprovalRepo leaveApplicationApprovalRepo,
            ISBLeaveApplicationApprovalRepo sbLeaveApplicationApprovalRepo,
            IProjectEmployeeRepo projectEmployeeRepo,
            IScienceBaseElectionRepo scienceBaseElectionRepo,
            IProjectLeaveCalculationRepo projectLeaveCalculationRepo,
            ISBLeaveCalculationRepo sbLeaveCalculationRepo,
            IProjectLeaveOrderRepo projectLeaveOrderRepo,
            ISBLeaveOrderRepo sbLeaveOrderRepo,
            IAccountantCalendarDayService calendarDayService,
            DocumentService documentService,
            EmailSendingServiceImpl emailService) {

        this.leaveApplicationRepo = leaveApplicationRepo;
        this.leaveApplicationApprovalRepo = leaveApplicationApprovalRepo;
        this.sbLeaveApplicationApprovalRepo = sbLeaveApplicationApprovalRepo;
        this.projectEmployeeRepo = projectEmployeeRepo;
        this.scienceBaseElectionRepo = scienceBaseElectionRepo;
        this.projectLeaveCalculationRepo = projectLeaveCalculationRepo;
        this.sbLeaveCalculationRepo = sbLeaveCalculationRepo;
        this.projectLeaveOrderRepo = projectLeaveOrderRepo;
        this.sbLeaveOrderRepo = sbLeaveOrderRepo;
        this.calendarDayService = calendarDayService;
        this.documentService = documentService;
        this.emailService = emailService;
    }

    @Override
    @Transactional
    public void create(LocalDate leaveStartDate, LocalDate leaveEndDate, LocalDate applicationDate, Employee employee
            , Boolean workOnMovedWorkingDays) throws Exception {

        if (leaveStartDate == null || leaveEndDate == null || applicationDate == null) {
            throw new Exception("Ievades parametri nevar būt tukši.");
        }

        if (leaveStartDate.isAfter(leaveEndDate)) {
            throw new Exception("Beigu datums nevar būt agrāks par sākuma datumu.");
        }

        if (hasOverlappingLeave(employee.getIdEmployee(), leaveStartDate, leaveEndDate)) {
            throw new Exception("Jaunais iesniegums pārklājas ar citu esošu iesniegumu.");
        }

        float requestedLeaveDays = calculateFinalLeaveDays(leaveStartDate, leaveEndDate, workOnMovedWorkingDays);

        if (requestedLeaveDays <= 0) {
            throw new Exception("Nederīgs atvaļinājuma dienu skaits.");
        }

        validateSufficientLeaveDays(employee, requestedLeaveDays);
        validateYearlyLeaveLimitCombined(employee, requestedLeaveDays, leaveStartDate);

        if (Boolean.TRUE.equals(workOnMovedWorkingDays) && calendarDayService.hasWorkingDaysInRange(leaveStartDate,
                leaveEndDate)) {

            LocalDate movedDay = findFirstMovedWorkingDay(leaveStartDate, leaveEndDate);

            if (movedDay == null) {
                throw new Exception("Neizdevās atrast pārcelto darba dienu.");
            }

            if (leaveStartDate.isBefore(movedDay)) {
                createSingleApplication(leaveStartDate, movedDay.minusDays(1), applicationDate, employee,
                        workOnMovedWorkingDays);
            }

            if (leaveEndDate.isAfter(movedDay)) {
                createSingleApplication(movedDay.plusDays(1), leaveEndDate, applicationDate, employee,
                        workOnMovedWorkingDays);
            }

            return;
        }

        createSingleApplication(leaveStartDate, leaveEndDate, applicationDate, employee, workOnMovedWorkingDays);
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
            createLeaveOrdersFromApprovedApplication(leaveApplicationId);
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

    @Override
    @Transactional
    public void createLeaveOrdersFromApprovedApplication(int leaveApplicationId) throws Exception {

        LeaveApplication leaveApplication =
                leaveApplicationRepo.findById(leaveApplicationId).orElseThrow(() -> new Exception("Iesniegums nav " +
                        "atrasts"));

        if (!leaveApplication.isApprovedByAll()) {
            throw new Exception("Iesniegums nav pilnībā apstiprināts");
        }

        Employee employee = leaveApplication.getEmployee();
        LocalDate leaveStartDate = leaveApplication.getLeaveStartDate();
        LocalDate leaveEndDate = leaveApplication.getLeaveEndDate();

        int requestedDays = (int) Math.floor(calculateFinalLeaveDays(leaveStartDate, leaveEndDate,
                leaveApplication.getWorkOnMovedWorkingDays()));

        if (requestedDays <= 0) {
            throw new Exception("Nederīgs atvaļinājuma dienu skaits");
        }

        List<ProjectEmployee> projectEmployees =
                projectEmployeeRepo.findByEmployee_IdEmployee(employee.getIdEmployee());

        List<ScienceBaseElection> scienceBaseElections =
                scienceBaseElectionRepo.findByEmployee_IdEmployee(employee.getIdEmployee());

        if (projectEmployees.isEmpty() && scienceBaseElections.isEmpty()) {
            throw new Exception("Darbiniekam nav atvaļinājuma avotu");
        }

        int remaining = requestedDays;

        boolean hasProjects = !projectEmployees.isEmpty();
        boolean hasScienceBase = !scienceBaseElections.isEmpty();

        if (hasProjects && hasScienceBase) {

            int half = requestedDays / 2;

            int assignedProjects = assignFromProjects(projectEmployees, half, leaveStartDate, leaveEndDate);

            int assignedScience = assignFromScienceBase(scienceBaseElections, requestedDays - half, leaveStartDate,
                    leaveEndDate);

            remaining = requestedDays - assignedProjects - assignedScience;
        }

        if (remaining > 0 && hasProjects) {
            remaining -= assignFromProjects(projectEmployees, remaining, leaveStartDate, leaveEndDate);
        }

        if (remaining > 0 && hasScienceBase) {
            remaining -= assignFromScienceBase(scienceBaseElections, remaining, leaveStartDate, leaveEndDate);
        }

        if (remaining > 0) {
            throw new Exception(
                    "Nepietiek atvaļinājuma dienu.");
        }
    }

    private String generateOrderNr() {
        Random random = new Random();
        int number = random.nextInt(900000) + 100000;
        return String.valueOf(number);
    }

    private void validateSufficientLeaveDays(Employee employee, float requestedLeaveDays) throws Exception {

        float total = 0f;

        for (ProjectEmployee projectEmployee :
                projectEmployeeRepo.findByEmployee_IdEmployee(employee.getIdEmployee())) {

            ProjectLeaveCalculation projectLeaveCalculation =
                    projectLeaveCalculationRepo.findByProjectEmployee(projectEmployee).orElseThrow(() -> new Exception("Projekta aprēķins nav atrasts"));
            total += projectLeaveCalculation.getRemainingLeaveDays();
        }

        for (ScienceBaseElection sbElection :
                scienceBaseElectionRepo.findByEmployee_IdEmployee(employee.getIdEmployee())) {

            SBLeaveCalculation sbCalculation =
                    sbLeaveCalculationRepo.findByScienceBaseElection(sbElection).orElseThrow(() -> new Exception("Zin" +
                            "ātnes bāzes aprēķins nav atrasts"));
            total += sbCalculation.getRemainingLeaveDays();
        }

        if (total < requestedLeaveDays) {
            throw new Exception("Nav pietiekami daudz atvaļinājuma dienu");
        }
    }

    private void validateYearlyLeaveLimitCombined(Employee employee, float requestedLeaveDays,
                                                  LocalDate referenceDate) throws Exception {

        int year = referenceDate.getYear();
        LocalDate yearStart = LocalDate.of(year, 1, 1);
        LocalDate yearEnd = LocalDate.of(year, 12, 31);

        float used = 0f;

        for (ProjectLeaveOrder order :
                projectLeaveOrderRepo.findByProjectEmployee_Employee_IdEmployeeAndDeletedFalseAndPeriodStartDateLessThanEqualAndPeriodEndDateGreaterThanEqual(employee.getIdEmployee(), yearEnd, yearStart)) {
            used += order.getLeaveDays();
        }

        for (SBLeaveOrder order :
                sbLeaveOrderRepo.findByScienceBaseElection_Employee_IdEmployeeAndDeletedFalseAndPeriodStartDateLessThanEqualAndPeriodEndDateGreaterThanEqual(employee.getIdEmployee(), yearEnd, yearStart)) {
            used += order.getLeaveDays();
        }

        boolean hasScienceBase = scienceBaseElectionRepo.existsByEmployee_IdEmployee(employee.getIdEmployee());

        float maxAllowed = hasScienceBase ? 56f : 28f;

        if (used + requestedLeaveDays > maxAllowed) {
            throw new Exception("Pārsniegts maksimālais atvaļinājuma dienu limits gadā");
        }
    }

    private float calculateFinalLeaveDays(LocalDate start, LocalDate end, Boolean workOnMovedWorkingDays) throws Exception {

        int calendarDays = (int) ChronoUnit.DAYS.between(start, end) + 1;

        int freeDays = calendarDayService.countFreeDaysInRange(start, end);

        int movedDays = calendarDayService.countWorkingDaysInRange(start, end);

        if (movedDays > 0 && workOnMovedWorkingDays == null) {
            throw new Exception("Atvaļinājuma periodā ir pārceltās darba dienas. Nepieciešama lietotāja izvēle.");
        }

        int vacationDays = calendarDays - freeDays;

        if (movedDays > 0) {

            if (workOnMovedWorkingDays) {
                vacationDays -= movedDays;
            } else {
                vacationDays += movedDays;
            }
        }

        return vacationDays;
    }

    private LocalDate findFirstMovedWorkingDay(LocalDate start, LocalDate end) {

        List<AccountantCalendarDay> days = calendarDayService.getCalendarDaysInRange(start, end);

        for (AccountantCalendarDay day : days) {
            if (day.getType() == CalendarDayType.WORKING) {
                return day.getDate();
            }
        }

        return null;
    }

    private void createSingleApplication(LocalDate leaveStartDate, LocalDate leaveEndDate, LocalDate applicationDate,
                                         Employee employee, Boolean workOnMovedWorkingDays) {

        LeaveApplication application = new LeaveApplication(leaveStartDate, leaveEndDate, applicationDate, false,
                employee, Status.SUBMITTED, false);

        application.setWorkOnMovedWorkingDays(workOnMovedWorkingDays);

        leaveApplicationRepo.save(application);

        for (ProjectEmployee projectEmployee :
                projectEmployeeRepo.findByEmployee_IdEmployee(employee.getIdEmployee())) {

            Employee approver = projectEmployee.getProject().getLeaveApprover();

            boolean exists = leaveApplicationApprovalRepo.existsByLeaveApplicationAndApprover(application, approver);

            if (!exists) {
                LeaveApplicationApproval approval = new LeaveApplicationApproval();
                approval.setLeaveApplication(application);
                approval.setApprover(approver);
                approval.setApproved(false);

                leaveApplicationApprovalRepo.save(approval);
            }
        }

        for (ScienceBaseElection sbElection :
                scienceBaseElectionRepo.findByEmployee_IdEmployee(employee.getIdEmployee())) {

            Employee approver = sbElection.getScienceBase().getApprover();

            boolean exists = sbLeaveApplicationApprovalRepo.existsByLeaveApplicationAndApprover(application, approver);

            if (!exists) {
                SBLeaveApplicationApproval approval = new SBLeaveApplicationApproval();
                approval.setLeaveApplication(application);
                approval.setApprover(approver);
                approval.setApproved(false);

                sbLeaveApplicationApprovalRepo.save(approval);
            }
        }

        application.setStatus(Status.PENDING_APPROVAL);
        leaveApplicationRepo.save(application);
    }

    private int assignFromProjects(List<ProjectEmployee> projectEmployees, int target, LocalDate start,
                                   LocalDate end) throws Exception {

        int assigned = 0;

        for (ProjectEmployee projectEmployee : projectEmployees) {
            if (assigned >= target) break;

            ProjectLeaveCalculation projectCalculation =
                    projectLeaveCalculationRepo.findByProjectEmployee(projectEmployee).orElseThrow(() -> new Exception("Projekta aprēķins nav atrasts"));

            int available = (int) projectCalculation.getRemainingLeaveDays();
            if (available <= 0) continue;

            int used = Math.min(available, target - assigned);

            /*projectLeaveOrderRepo.save(new ProjectLeaveOrder(generateOrderNr(), LocalDate.now(), used, start, end,
                    projectEmployee, false));*/
            
            ProjectLeaveOrder savedOrder = projectLeaveOrderRepo.save(
                    new ProjectLeaveOrder(generateOrderNr(), LocalDate.now(), used, start, end, projectEmployee, false)
            );

            String filePath = "documents/leave_orders/PROJECT_" + savedOrder.getOrderNr() + ".docx";
            documentService.createProjectRikojumsDocx(savedOrder, filePath);
            
            Employee emp = projectEmployee.getEmployee();
            String to = emp.getEpasts(); // pie Tevis tā ir

            emailService.sendOrderWithAttachment(
                    to,
                    "Rīkojums par atvaļinājumu (projekts)",
                    "Labdien!\n\nPielikumā rīkojums par atvaļinājumu.\n\nAr cieņu,\nSistēma",
                    new File(filePath)
            );


            projectCalculation.setRemainingLeaveDays((float) available - used);
            projectLeaveCalculationRepo.save(projectCalculation);

            assigned += used;
        }

        return assigned;
    }

    private int assignFromScienceBase(List<ScienceBaseElection> elections, int target, LocalDate start,
                                      LocalDate end) throws Exception {

        int assigned = 0;

        for (ScienceBaseElection sbElection : elections) {
            if (assigned >= target) break;

            SBLeaveCalculation sbCalculation =
                    sbLeaveCalculationRepo.findByScienceBaseElection(sbElection).orElseThrow(() -> new Exception("Zin" +
                            "ātnes bāzes aprēķins nav atrasts"));

            int available = (int) sbCalculation.getRemainingLeaveDays();
            if (available <= 0) continue;

            int used = Math.min(available, target - assigned);

            /*sbLeaveOrderRepo.save(new SBLeaveOrder(generateOrderNr(), LocalDate.now(), used, start, end, sbElection,
                    false));*/
            
            SBLeaveOrder savedOrder = sbLeaveOrderRepo.save(
                    new SBLeaveOrder(generateOrderNr(), LocalDate.now(), used, start, end, sbElection, false)
            );

            String filePath = "documents/leave_orders/SCIENCEBASE_" + savedOrder.getOrderNr() + ".docx";
            documentService.createScienceBaseRikojumsDocx(savedOrder, filePath);

            Employee emp = sbElection.getEmployee();
            String to = emp.getEpasts();

            emailService.sendOrderWithAttachment(
                    to,
                    "Rīkojums par atvaļinājumu (zinātniskā bāze)",
                    "Labdien!\n\nPielikumā rīkojums par atvaļinājumu.\n\nAr cieņu,\nSistēma",
                    new File(filePath)
            );
            
            
            sbCalculation.setRemainingLeaveDays(available - used);
            sbLeaveCalculationRepo.save(sbCalculation);

            assigned += used;
        }

        return assigned;
    }

}
