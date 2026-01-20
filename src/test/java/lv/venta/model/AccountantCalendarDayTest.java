package lv.venta.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class AccountantCalendarDayTest {

    @Test
    void testConstructorWithAllParameters() {
        LocalDate date = LocalDate.of(2026, 5, 1);
        CalendarDayType type = CalendarDayType.FREE;
        String description = "Darba svētki";

        AccountantCalendarDay day = new AccountantCalendarDay(date, type, description);

        assertEquals(date, day.getDate());
        assertEquals(type, day.getType());
        assertEquals(description, day.getDescription());
        assertFalse(day.isDeleted());
    }

    @Test
    void testNoArgsConstructor() {
        AccountantCalendarDay day = new AccountantCalendarDay();
        assertNotNull(day);
    }

    @Test
    void testSettersAndGetters() {
        AccountantCalendarDay day = new AccountantCalendarDay();
        LocalDate date = LocalDate.of(2026, 12, 25);
        CalendarDayType type = CalendarDayType.WORKING;
        String description = "Test description";

        day.setDate(date);
        day.setType(type);
        day.setDescription(description);
        day.setDeleted(true);

        assertEquals(date, day.getDate());
        assertEquals(type, day.getType());
        assertEquals(description, day.getDescription());
        assertTrue(day.isDeleted());
    }

    @Test
    void testDefaultDeletedValue() {
        AccountantCalendarDay day = new AccountantCalendarDay(
                LocalDate.now(),
                CalendarDayType.FREE,
                "Test"
        );
        assertFalse(day.isDeleted());
    }
}