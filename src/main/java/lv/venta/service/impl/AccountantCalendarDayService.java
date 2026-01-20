package lv.venta.service.impl;

import lv.venta.model.AccountantCalendarDay;
import lv.venta.model.CalendarDayType;
import lv.venta.repo.IAccountantCalendarDayRepo;
import lv.venta.service.IAccountantCalendarDayService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AccountantCalendarDayService implements IAccountantCalendarDayService {

    private final IAccountantCalendarDayRepo calendarDayRepo;

    public AccountantCalendarDayService(IAccountantCalendarDayRepo calendarDayRepo) {
        this.calendarDayRepo = calendarDayRepo;
    }

    @Override
    public AccountantCalendarDay create(LocalDate date, CalendarDayType type, String description) throws Exception {

        Optional<AccountantCalendarDay> existingOpt = calendarDayRepo.findByDate(date);

        if (existingOpt.isPresent()) {AccountantCalendarDay existing = existingOpt.get();

            if (existing.isDeleted()) {
                existing.setDeleted(false);
                existing.setType(type);
                existing.setDescription(description);
                return calendarDayRepo.save(existing);
            } else {
                throw new Exception("Kalendārā diena jau eksistē priekš datuma: " + date);
            }
        }

        AccountantCalendarDay day = new AccountantCalendarDay(date, type, description);
        return calendarDayRepo.save(day);
    }


    @Override
    public List<AccountantCalendarDay> retrieveAll() {
        return calendarDayRepo.findByDeletedFalse();
    }

    @Override
    public AccountantCalendarDay retrieveById(int id) throws Exception {
        return calendarDayRepo.findById(id).filter(day -> !day.isDeleted()).orElseThrow(() -> new Exception("Kalendār" +
                "ā diena ar id: (" + id + ") netika atrasta."));
    }

    @Override
    public AccountantCalendarDay update(int id, LocalDate date, CalendarDayType type, String description) throws Exception {

        AccountantCalendarDay day = retrieveById(id);

        day.setDate(date);
        day.setType(type);
        day.setDescription(description);

        return calendarDayRepo.save(day);
    }

    @Override
    public void deleteById(int id) throws Exception {
        if (!calendarDayRepo.existsById(id)) {
            throw new Exception("Kalendārā diena ar id: (" + id + ") neeksistē.");
        }

        AccountantCalendarDay day = retrieveById(id);
        day.setDeleted(true);
        calendarDayRepo.save(day);

    }

    @Override
    public List<AccountantCalendarDay> getCalendarDaysInRange(LocalDate start, LocalDate end) {

        if (start.isAfter(end)) {
            return new ArrayList<>();
        }

        return calendarDayRepo.findByDateBetweenAndDeletedFalse(start, end);
    }

    @Override
    public boolean hasFreeDaysInRange(LocalDate start, LocalDate end) {

        List<AccountantCalendarDay> days = getCalendarDaysInRange(start, end);

        for (AccountantCalendarDay day : days) {
            if (day.getType() == CalendarDayType.FREE) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean hasWorkingDaysInRange(LocalDate start, LocalDate end) {

        List<AccountantCalendarDay> days = getCalendarDaysInRange(start, end);

        for (AccountantCalendarDay day : days) {
            if (day.getType() == CalendarDayType.WORKING) {
                return true;
            }
        }

        return false;
    }

    @Override
    public int countFreeDaysInRange(LocalDate start, LocalDate end) {

        int count = 0;

        for (AccountantCalendarDay day :
                calendarDayRepo.findByDateBetweenAndDeletedFalse(start, end)) {

            if (day.getType() == CalendarDayType.FREE) {
                count++;
            }
        }

        return count;
    }

    @Override
    public int countWorkingDaysInRange(LocalDate start, LocalDate end) {

        int count = 0;

        for (AccountantCalendarDay day :
                calendarDayRepo.findByDateBetweenAndDeletedFalse(start, end)) {

            if (day.getType() == CalendarDayType.WORKING) {
                count++;
            }
        }

        return count;
    }
}
