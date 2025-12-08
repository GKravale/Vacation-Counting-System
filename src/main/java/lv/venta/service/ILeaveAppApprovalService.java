package lv.venta.service;

import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import lv.venta.model.LeaveApplicationApproval;
import lv.venta.model.ProjectEmployee;

import java.time.LocalDate;
import java.util.List;

public interface ILeaveAppApprovalService {
    void create(LocalDate approvalDate, Boolean isApproved, Employee approver,
                LeaveApplication leaveApplication, ProjectEmployee projectEmployee) throws Exception;

    LeaveApplicationApproval retrieveById(int idLeaveApplicationApproval) throws Exception;

    List<LeaveApplicationApproval> retrieveAll() throws Exception;

    void updateById(int idLeaveApplicationApproval, Boolean isApproved, Employee approver) throws Exception;

    void deleteById(int idLeaveApplicationApproval) throws Exception;
}
