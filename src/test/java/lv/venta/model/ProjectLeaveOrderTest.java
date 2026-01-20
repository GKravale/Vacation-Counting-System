package lv.venta.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ProjectLeaveOrderTest {

    private ProjectEmployee projectEmployee;

    @BeforeEach
    void setUp() {
        Department department = new Department("IT nodaļa", false);
        Employee employee = new Employee("Jānis", "Bērziņš", department,
                "janis@example.com", false);
        Employee approver = new Employee("Anna", "Kalniņa", department,
                "anna@example.com", false);
        Project project = new Project("Test Project", "TEST-01", LocalDate.of(2025, 1, 1),
                LocalDate.of(2026, 12, 31), approver, false);
        projectEmployee = new ProjectEmployee(employee, project, "Developer",
                LocalDate.of(2025, 1, 1), LocalDate.of(2026, 12, 31), false);
    }

    @Test
    void testConstructorWithAllParameters() {
        String orderNr = "P/2026";
        LocalDate orderDate = LocalDate.of(2026, 5, 1);
        float leaveDays = 14.0f;
        LocalDate startDate = LocalDate.of(2026, 6, 1);
        LocalDate endDate = LocalDate.of(2026, 6, 14);

        ProjectLeaveOrder order = new ProjectLeaveOrder(
                orderNr, orderDate, leaveDays, startDate, endDate, projectEmployee, false
        );

        assertEquals(orderNr, order.getOrderNr());
        assertEquals(orderDate, order.getOrderDate());
        assertEquals(leaveDays, order.getLeaveDays());
        assertEquals(startDate, order.getPeriodStartDate());
        assertEquals(endDate, order.getPeriodEndDate());
        assertEquals(projectEmployee, order.getProjectEmployee());
        assertFalse(order.isDeleted());
    }

    @Test
    void testNoArgsConstructor() {
        ProjectLeaveOrder order = new ProjectLeaveOrder();
        assertNotNull(order);
    }

    @Test
    void testSettersAndGetters() {
        ProjectLeaveOrder order = new ProjectLeaveOrder();
        String orderNr = "A/2026";
        LocalDate orderDate = LocalDate.now();
        float leaveDays = 21.0f;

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
        ProjectLeaveOrder order = new ProjectLeaveOrder();
        order.setOrderNr("P/2026");

        assertTrue(order.getOrderNr().matches("[A-Z/0-9\\-]{6}"));
    }
}