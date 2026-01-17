package lv.venta.repo;

import lv.venta.model.SBLeaveOrder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import lv.venta.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISBLeaveOrderRepo extends JpaRepository<SBLeaveOrder, Integer> {
    boolean existsByOrderNr(String orderNr);
    
    ArrayList<SBLeaveOrder> findByDeletedFalse();

    boolean existsByScienceBaseElection_Employee_IdEmployee(int idEmployee);

    List<SBLeaveOrder> findByScienceBaseElection_Employee_IdEmployeeAndDeletedFalseAndPeriodStartDateLessThanEqualAndPeriodEndDateGreaterThanEqual(int idEmployee, LocalDate yearEnd, LocalDate yearStart);
}
