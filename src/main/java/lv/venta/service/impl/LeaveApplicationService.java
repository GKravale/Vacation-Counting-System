package lv.venta.service.impl;

import jakarta.transaction.Transactional;
import lv.venta.model.*;
import lv.venta.repo.*;
import lv.venta.service.ILeaveApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    @Override
    @Transactional
    public void create(LocalDate leaveStartDate, LocalDate leaveEndDate, LocalDate applicationDate,
                       Boolean isApprovedByAll, Employee employee, Status status) throws Exception {

        if (leaveStartDate == null || leaveEndDate == null || applicationDate == null || isApprovedByAll == null) {
            throw new Exception("Ievades parametri nevar būt tukši.");
        }

        if (!leaveApplicationRepo.existsByLeaveStartDateAndLeaveEndDateAndEmployee(leaveStartDate, leaveEndDate,
                employee)) {

            LeaveApplication newLeaveApplication = new LeaveApplication(leaveStartDate, leaveEndDate, applicationDate
                    , false, employee, Status.SUBMITTED, false);

            leaveApplicationRepo.save(newLeaveApplication);

            List<ProjectEmployee> projectEmployees =
                    projectEmployeeRepo.findByEmployee_IdEmployee(employee.getIdEmployee());

            for (ProjectEmployee projectEmployee : projectEmployees) {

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

                SBLeaveApplicationApproval approval = new SBLeaveApplicationApproval();

                approval.setLeaveApplication(newLeaveApplication);
                approval.setApprover(scienceBaseElection.getScienceBase().getApprover());
                approval.setScienceBaseElection(scienceBaseElection);
                approval.setApproved(false);
                approval.setApprovalDate(null);
                approval.setRejectionReason(null);

                sbLeaveApplicationApprovalRepo.save(approval);

                newLeaveApplication.setStatus(Status.PENDING_APPROVAL);
                leaveApplicationRepo.save(newLeaveApplication);
            }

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
        if(lApp.isDeleted()) {
        	throw new Exception("Leave Application with given id has been deleted");
        }

        Employee emp = lApp.getEmployee();
        if(emp != null && emp.isDeleted()) {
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
        	if(emp != null && emp.isDeleted()) {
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
}
