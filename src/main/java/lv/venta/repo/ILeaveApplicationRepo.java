package lv.venta.repo;

import lv.venta.model.LeaveApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ILeaveApplicationRepo extends JpaRepository<LeaveApplication, Integer> {
}
