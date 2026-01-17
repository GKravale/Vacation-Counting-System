package lv.venta.repo;

import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import lv.venta.model.LeaveApplicationApproval;
import lv.venta.model.ProjectEmployee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface ILeaveApplicationApprovalRepo extends JpaRepository<LeaveApplicationApproval, Integer> {
	boolean existsByApprovalDateAndLeaveApplication(LocalDate approvalDate, LeaveApplication leaveApplication);

	ArrayList<LeaveApplicationApproval> findByDeletedFalse();

	Optional<LeaveApplicationApproval> findByLeaveApplication_IdLeaveApplicationAndApprover_IdEmployee(
			int leaveApplicationId, int approverId);

	List<LeaveApplicationApproval> findByApprover_IdEmployeeAndApprovalDateIsNull(int approverId);

	boolean existsByLeaveApplicationAndApprovalDateIsNull(LeaveApplication leaveApplication);

	List<LeaveApplicationApproval> findByLeaveApplication_Employee(Employee employee);

	List<LeaveApplicationApproval> findByApprover(Employee approver);

    boolean existsByLeaveApplicationAndApprover(LeaveApplication application, Employee approver);
}
