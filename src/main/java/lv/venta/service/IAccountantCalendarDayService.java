package lv.venta.service;

import lv.venta.model.AccountantCalendarDay;
import lv.venta.model.CalendarDayType;

import java.time.LocalDate;
import java.util.List;

public interface IAccountantCalendarDayService {
    AccountantCalendarDay create(LocalDate date, CalendarDayType type, String description) throws Exception;

    List<AccountantCalendarDay> retrieveAll();

    AccountantCalendarDay retrieveById(int id) throws Exception;

    AccountantCalendarDay update(int id, LocalDate date, CalendarDayType type, String description) throws Exception;

    void deleteById(int id) throws Exception;

    List<AccountantCalendarDay> getCalendarDaysInRange(LocalDate start, LocalDate end);

    boolean hasFreeDaysInRange(LocalDate start, LocalDate end);

    boolean hasWorkingDaysInRange(LocalDate start, LocalDate end);

    int countFreeDaysInRange(LocalDate start, LocalDate end);

    int countWorkingDaysInRange(LocalDate start, LocalDate end);
}
