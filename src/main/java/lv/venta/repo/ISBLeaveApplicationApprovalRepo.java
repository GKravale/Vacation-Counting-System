package lv.venta.repo;

import lv.venta.model.SBLeaveApplicationApproval;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISBLeaveApplicationApprovalRepo extends JpaRepository<SBLeaveApplicationApproval, Integer> {
}
