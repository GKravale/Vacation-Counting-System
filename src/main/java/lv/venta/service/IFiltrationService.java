package lv.venta.service;

import lv.venta.model.Project;
import lv.venta.model.ScienceBase;
import lv.venta.model.ScienceBaseElection;

import java.util.Collection;

public interface IFiltrationService {
    String retrieveEmployeeNameAndSurnameById(int idEmployee) throws Exception;

    Collection<Project> retrieveAllProjectsByEmployeeId(int idEmployee) throws Exception;

    Collection<ScienceBase> retrieveAllScienceBasesByEmployeeId(int idEmployee) throws Exception;

    float retrieveRemainingLeaveDaysByEmployeeAndProject(int employeeId, int projectId) throws Exception;

    float retrieveRemainingLeaveDaysByEmployeeAndScienceBase(int employeeId, int scienceBaseId) throws Exception;
}
