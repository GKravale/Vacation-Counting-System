package lv.venta.service;

import lv.venta.dto.PendingLeaveApprovalDTO;
import lv.venta.model.Project;
import lv.venta.model.ScienceBase;
import lv.venta.model.ScienceBaseElection;

import java.util.Collection;
import java.util.List;

public interface IFiltrationService {
    String retrieveEmployeeNameAndSurnameById(int idEmployee) throws Exception;

    Collection<Project> retrieveAllProjectsByEmployeeId(int idEmployee) throws Exception;

    Collection<ScienceBase> retrieveAllScienceBasesByEmployeeId(int idEmployee) throws Exception;

    float retrieveRemainingLeaveDaysByEmployeeAndProject(int employeeId, int projectId) throws Exception;

    float retrieveRemainingLeaveDaysByEmployeeAndScienceBase(int employeeId, int scienceBaseId) throws Exception;

    float retrieveAllRemainingLeaveDaysByEmployee(int employeeId) throws Exception;

    List<PendingLeaveApprovalDTO> getPendingApprovalsForApprover(int approverId);
}
