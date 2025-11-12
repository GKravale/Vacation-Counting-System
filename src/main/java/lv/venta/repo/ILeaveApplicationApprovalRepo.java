package lv.venta.repo;

import lv.venta.model.LeaveApplicationApproval;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ILeaveApplicationApprovalRepo extends JpaRepository<LeaveApplicationApproval, Integer> {
}
