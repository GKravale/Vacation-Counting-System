package lv.venta.service.impl;

import lv.venta.dto.PendingLeaveApprovalDTO;
import lv.venta.model.*;
import lv.venta.repo.*;
import lv.venta.service.IFiltrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class FiltrationService implements IFiltrationService {

    @Autowired
    private IEmployeeRepo employeeRepo;

    @Autowired
    private IProjectEmployeeRepo projectEmployeeRepo;

    @Autowired
    private IScienceBaseElectionRepo scienceBaseElectionRepo;

    @Autowired
    private IProjectLeaveCalculationRepo projectLeaveCalculationRepo;

    @Autowired
    private ISBLeaveCalculationRepo sbLeaveCalculationRepo;

    @Autowired
    private IProjectRepo projectRepo;

    @Autowired
    private IScienceBaseRepo scienceBaseRepo;

    @Autowired
    private ILeaveApplicationApprovalRepo leaveApplicationApprovalRepo;

    @Autowired
    private ISBLeaveApplicationApprovalRepo sbLeaveApplicationApprovalRepo;

    @Autowired
    private ILeaveApplicationRepo leaveApplicationRepo;

    @Override
    public String retrieveEmployeeNameAndSurnameById(int idEmployee) throws Exception {
        Employee employee =
                employeeRepo.findById(idEmployee).orElseThrow(() -> new Exception("Darbinieks ar ID: (" + idEmployee + ") nav atrasts."));

        return employee.getName() + " " + employee.getSurname();
    }

    @Override
    public Collection<Project> retrieveAllProjectsByEmployeeId(int idEmployee) throws Exception {
        List<Project> projects = projectRepo.findByProjectEmployees_Employee_IdEmployee(idEmployee);

        if (projects.isEmpty()) {
            throw new Exception("Darbinieks ar ID (" + idEmployee + ") nav piesaistīts nevienam projektam.");
        }
        return projects;
    }

    @Override
    public Collection<ScienceBase> retrieveAllScienceBasesByEmployeeId(int idEmployee) throws Exception {
        List<ScienceBase> scienceBases = scienceBaseRepo.findByScienceBaseElection_Employee_IdEmployee(idEmployee);

        if (scienceBases.isEmpty()) {
            throw new Exception("Darbinieks ar ID (" + idEmployee + ") nav piesaistīts nevienai zinātnes bāzei.");
        }
        return scienceBases;
    }

    @Override
    public float retrieveRemainingLeaveDaysByEmployeeAndProject(int employeeId, int projectId) throws Exception {

        ProjectLeaveCalculation calculation =
                projectLeaveCalculationRepo.findByProjectEmployee_Employee_IdEmployeeAndProjectEmployee_Project_IdProject(employeeId, projectId).orElseThrow(() -> new Exception("Nav atrasts aprēķins darbiniekam (" + employeeId + ") projektā (" + projectId + ")"));

        return calculation.getRemainingLeaveDays();
    }


    @Override
    public float retrieveRemainingLeaveDaysByEmployeeAndScienceBase(int employeeId, int scienceBaseId) throws Exception {

        SBLeaveCalculation calculation =
                sbLeaveCalculationRepo.findByScienceBaseElection_Employee_IdEmployeeAndScienceBaseElection_ScienceBase_IdScienceBase(employeeId, scienceBaseId).orElseThrow(() -> new Exception("Nav atrasts aprēķins darbiniekam (" + employeeId + ") zinātnes bāzē (" + scienceBaseId + ")"));

        return calculation.getRemainingLeaveDays();
    }

    @Override
    public float retrieveAllRemainingLeaveDaysByEmployee(int employeeId) throws Exception {
        float totalDays = 0;

        Collection<Project> projects = retrieveAllProjectsByEmployeeId(employeeId);

        for (Project p : projects) {
            totalDays += retrieveRemainingLeaveDaysByEmployeeAndProject(employeeId, p.getIdProject());
        }

        Collection<ScienceBase> scienceBases = retrieveAllScienceBasesByEmployeeId(employeeId);

        for (ScienceBase sb : scienceBases) {
            totalDays += retrieveRemainingLeaveDaysByEmployeeAndScienceBase(employeeId, sb.getIdScienceBase());
        }

        return totalDays;
    }


    @Override
    public List<PendingLeaveApprovalDTO> getPendingApprovalsForApprover(int approverId) {

        List<PendingLeaveApprovalDTO> result = new ArrayList<>();

        for (LeaveApplicationApproval approval :
                leaveApplicationApprovalRepo.findByApprover_IdEmployeeAndApprovalDateIsNull(approverId)) {

            LeaveApplication leaveApplication = approval.getLeaveApplication();

            if (isNotInResult(result, leaveApplication.getIdLeaveApplication())) {
                Employee employee = leaveApplication.getEmployee();
                result.add(new PendingLeaveApprovalDTO(leaveApplication.getIdLeaveApplication(), employee.getName(),
                        employee.getSurname(), leaveApplication.getLeaveStartDate(),
                        leaveApplication.getLeaveEndDate()));
            }
        }

        for (SBLeaveApplicationApproval approval :
                sbLeaveApplicationApprovalRepo.findByApprover_IdEmployeeAndApprovalDateIsNull(approverId)) {

            LeaveApplication leaveApplication = approval.getLeaveApplication();

            if (isNotInResult(result, leaveApplication.getIdLeaveApplication())) {
                Employee employee = leaveApplication.getEmployee();
                result.add(new PendingLeaveApprovalDTO(leaveApplication.getIdLeaveApplication(), employee.getName(),
                        employee.getSurname(), leaveApplication.getLeaveStartDate(),
                        leaveApplication.getLeaveEndDate()));
            }
        }

        return result;
    }

    private boolean isNotInResult(List<PendingLeaveApprovalDTO> result, int leaveApplicationId) {
        for (PendingLeaveApprovalDTO dto : result) {
            if (dto.getLeaveApplicationId() == leaveApplicationId) {
                return false;
            }
        }
        return true;
    }

}
