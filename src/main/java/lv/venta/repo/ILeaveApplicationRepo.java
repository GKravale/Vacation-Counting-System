package lv.venta.repo;

import lv.venta.model.Employee;
import lv.venta.model.LeaveApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public interface ILeaveApplicationRepo extends JpaRepository<LeaveApplication, Integer> {

    boolean existsByLeaveStartDateAndLeaveEndDateAndEmployee(LocalDate leaveStartDate, LocalDate leaveEndDate, Employee employee);

    ArrayList<LeaveApplication> findByDeletedFalse();

    List<LeaveApplication> findByIsApprovedByAllFalse();

    List<LeaveApplication> findByEmployee(Employee employee);

    List<LeaveApplication> findByEmployee_IdEmployeeAndDeletedFalse(int employeeId);

}
