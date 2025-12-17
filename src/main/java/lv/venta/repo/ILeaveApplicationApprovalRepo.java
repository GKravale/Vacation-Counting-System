package lv.venta.repo;

import lv.venta.model.LeaveApplication;
import lv.venta.model.LeaveApplicationApproval;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ILeaveApplicationApprovalRepo extends JpaRepository<LeaveApplicationApproval, Integer> {

    Optional<LeaveApplicationApproval> findByLeaveApplication_IdLeaveApplicationAndApprover_IdEmployee(int leaveApplicationId, int approverId);

    List<LeaveApplicationApproval> findByApprover_IdEmployeeAndApprovalDateIsNull(int approverId);

    boolean existsByLeaveApplicationAndApprovalDateIsNull(LeaveApplication leaveApplication);
}
