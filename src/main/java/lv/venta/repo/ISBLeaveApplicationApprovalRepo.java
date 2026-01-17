package lv.venta.repo;

import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import lv.venta.model.SBLeaveApplicationApproval;
import lv.venta.model.ScienceBaseElection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface ISBLeaveApplicationApprovalRepo extends JpaRepository<SBLeaveApplicationApproval, Integer> {
    boolean existsByApprovalDateAndLeaveApplication(LocalDate approvalDate, LeaveApplication leaveApplication);

    ArrayList<SBLeaveApplicationApproval> findByDeletedFalse();

    Optional<SBLeaveApplicationApproval> findByLeaveApplication_IdLeaveApplicationAndApprover_IdEmployee(int leaveApplicationId, int approverId);

    List<SBLeaveApplicationApproval> findByApprover_IdEmployeeAndApprovalDateIsNull(int approverId);

    boolean existsByLeaveApplicationAndApprovalDateIsNull(LeaveApplication leaveApplication);

    boolean existsByLeaveApplicationAndApprover(LeaveApplication application, Employee approver);
}
