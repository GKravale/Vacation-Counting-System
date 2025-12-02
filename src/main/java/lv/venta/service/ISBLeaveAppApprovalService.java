package lv.venta.service;

import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import lv.venta.model.SBLeaveApplicationApproval;
import lv.venta.model.ScienceBaseElection;

import java.time.LocalDate;
import java.util.List;

public interface ISBLeaveAppApprovalService {
    void create(LocalDate approvalDate, Boolean isApproved, Employee approver,
                LeaveApplication leaveApplication, ScienceBaseElection scienceBaseElection) throws Exception;

    SBLeaveApplicationApproval retrieveById(int idSBLeaveApplicationApproval) throws Exception;

    List<SBLeaveApplicationApproval> retrieveAll() throws Exception;

    void updateById(int idSBLeaveApplicationApproval, Boolean isApproved, Employee approver) throws Exception;

    void deleteById(int idSBLeaveApplicationApproval) throws Exception;
}
