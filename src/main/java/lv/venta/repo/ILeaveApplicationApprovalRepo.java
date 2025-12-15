package lv.venta.repo;

import lv.venta.model.LeaveApplication;
import lv.venta.model.LeaveApplicationApproval;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.ArrayList;

public interface ILeaveApplicationApprovalRepo extends JpaRepository<LeaveApplicationApproval, Integer> {
    boolean existsByApprovalDateAndLeaveApplication(LocalDate approvalDate, LeaveApplication leaveApplication);
    
    ArrayList<LeaveApplicationApproval> findByDeletedFalse();
}
