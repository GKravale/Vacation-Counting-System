package lv.venta.repo;

import lv.venta.model.ProjectLeaveOrder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import lv.venta.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProjectLeaveOrderRepo extends JpaRepository<ProjectLeaveOrder, Integer> {
    boolean existsByOrderNr(String orderNr);
    
    ArrayList<ProjectLeaveOrder> findByDeletedFalse();

    boolean existsByProjectEmployee_Employee_IdEmployee(int idEmployee);

    List<ProjectLeaveOrder> findByProjectEmployee_Employee_IdEmployeeAndDeletedFalseAndPeriodStartDateLessThanEqualAndPeriodEndDateGreaterThanEqual(int idEmployee, LocalDate yearEnd, LocalDate yearStart);
}
