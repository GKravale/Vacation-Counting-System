package lv.venta.repo;

import lv.venta.model.AccountantCalendarDay;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IAccountantCalendarDayRepo extends JpaRepository<AccountantCalendarDay, Integer> {

    boolean existsByDateAndDeletedFalse(LocalDate date);

    List<AccountantCalendarDay> findByDeletedFalse();

    List<AccountantCalendarDay> findByDateBetweenAndDeletedFalse(LocalDate startDate, LocalDate endDate);

    Optional<AccountantCalendarDay> findByDate(LocalDate date);
}
