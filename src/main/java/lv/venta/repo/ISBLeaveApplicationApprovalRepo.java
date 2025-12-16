package lv.venta.repo;

import lv.venta.model.LeaveApplication;
import lv.venta.model.SBLeaveApplicationApproval;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.ArrayList;

public interface ISBLeaveApplicationApprovalRepo extends JpaRepository<SBLeaveApplicationApproval, Integer> {
    boolean existsByApprovalDateAndLeaveApplication(LocalDate approvalDate, LeaveApplication leaveApplication);
    
    ArrayList<SBLeaveApplicationApproval> findByDeletedFalse();
}
