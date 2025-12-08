package lv.venta.service.impl;

import lv.venta.model.*;
import lv.venta.repo.*;
import lv.venta.service.IFiltrationService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collection;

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

    @Override
    public String retrieveEmployeeNameAndSurnameById(int idEmployee) throws Exception {
        Employee employee =
                employeeRepo.findById(idEmployee).orElseThrow(() -> new Exception("Darbinieks ar ID: (" + idEmployee + ") nav atrasts."));

        return employee.getName() + " " + employee.getSurname();
    }

    @Override
    public Collection<Project> retrieveAllProjectsByEmployeeId(int idEmployee) throws Exception {
        Employee employee =
                employeeRepo.findById(idEmployee).orElseThrow(() -> new Exception("Darbinieks ar ID: (" + idEmployee + ") nav atrasts."));
        return employee.getProjects();

    }

    @Override
    public Collection<ScienceBaseElection> retrieveAllSBElectionsByEmployeeId(int idEmployee) throws Exception {
        Employee employee =
                employeeRepo.findById(idEmployee).orElseThrow(() -> new Exception("Darbinieks ar ID: (" + idEmployee + ") nav atrasts."));
        return employee.getScienceBaseElection();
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

}
