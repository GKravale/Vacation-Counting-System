package lv.venta.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class SBLeaveOrderTest {

    private ScienceBaseElection scienceBaseElection;

    @BeforeEach
    void setUp() {
        Department department = new Department("IT nodaļa", false);
        Employee employee = new Employee("Jānis", "Bērziņš", department,
                "janis@example.com", false);
        Employee approver = new Employee("Anna", "Kalniņa", department,
                "anna@example.com", false);
        StructuralUnit structuralUnit = new StructuralUnit("Bioloģijas fakultāte", false);
        ScienceBase scienceBase = new ScienceBase("Bioloģijas institūts", structuralUnit, approver, false);
        scienceBaseElection = new ScienceBaseElection(scienceBase, employee,
                LocalDate.of(2025, 1, 1), LocalDate.of(2026, 12, 31), false);
    }

    @Test
    void testConstructorWithAllParameters() {
        String orderNr = "S/2026";
        LocalDate orderDate = LocalDate.of(2026, 5, 1);
        float leaveDays = 14.0f;
        LocalDate startDate = LocalDate.of(2026, 6, 1);
        LocalDate endDate = LocalDate.of(2026, 6, 14);

        SBLeaveOrder order = new SBLeaveOrder(
                orderNr, orderDate, leaveDays, startDate, endDate, scienceBaseElection, false
        );

        assertEquals(orderNr, order.getOrderNr());
        assertEquals(orderDate, order.getOrderDate());
        assertEquals(leaveDays, order.getLeaveDays());
        assertEquals(startDate, order.getPeriodStartDate());
        assertEquals(endDate, order.getPeriodEndDate());
        assertEquals(scienceBaseElection, order.getScienceBaseElection());
        assertFalse(order.isDeleted());
    }

    @Test
    void testNoArgsConstructor() {
        SBLeaveOrder order = new SBLeaveOrder();
        assertNotNull(order);
    }

    @Test
    void testSettersAndGetters() {
        SBLeaveOrder order = new SBLeaveOrder();
        String orderNr = "B/2026";
        LocalDate orderDate = LocalDate.now();
        float leaveDays = 28.0f;

        order.setOrderNr(orderNr);
        order.setOrderDate(orderDate);
        order.setLeaveDays(leaveDays);
        order.setDeleted(true);

        assertEquals(orderNr, order.getOrderNr());
        assertEquals(orderDate, order.getOrderDate());
        assertEquals(leaveDays, order.getLeaveDays());
        assertTrue(order.isDeleted());
    }

    @Test
    void testOrderNumberFormat() {
        SBLeaveOrder order = new SBLeaveOrder();
        order.setOrderNr("S/2026");

        assertTrue(order.getOrderNr().matches("[A-Z/0-9\\-]{6}"));
    }
}