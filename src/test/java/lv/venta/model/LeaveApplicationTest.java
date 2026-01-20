package lv.venta.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class LeaveApplicationTest {

    private Employee testEmployee;
    private Department testDepartment;

    @BeforeEach
    void setUp() {
        testDepartment = new Department("IT nodaļa", false);
        testEmployee = new Employee("Jānis", "Bērziņš", testDepartment,
                "janis.berzins@example.com", false);
    }

    @Test
    void testConstructorWithAllParameters() {
        LocalDate startDate = LocalDate.of(2026, 6, 1);
        LocalDate endDate = LocalDate.of(2026, 6, 10);
        LocalDate applicationDate = LocalDate.of(2026, 5, 15);

        LeaveApplication application = new LeaveApplication(
                startDate, endDate, applicationDate, false, testEmployee, Status.PENDING_APPROVAL, false
        );

        assertEquals(startDate, application.getLeaveStartDate());
        assertEquals(endDate, application.getLeaveEndDate());
        assertEquals(applicationDate, application.getApplicationDate());
        assertFalse(application.isApprovedByAll());
        assertEquals(testEmployee, application.getEmployee());
        assertEquals(Status.PENDING_APPROVAL, application.getStatus());
        assertFalse(application.isDeleted());
    }

    @Test
    void testNoArgsConstructor() {
        LeaveApplication application = new LeaveApplication();
        assertNotNull(application);
    }

    @Test
    void testSettersAndGetters() {
        LeaveApplication application = new LeaveApplication();
        LocalDate startDate = LocalDate.of(2026, 7, 1);
        LocalDate endDate = LocalDate.of(2026, 7, 15);

        application.setLeaveStartDate(startDate);
        application.setLeaveEndDate(endDate);
        application.setApprovedByAll(true);
        application.setStatus(Status.APPROVED);
        application.setDeleted(true);
        application.setWorkOnMovedWorkingDays(true);

        assertEquals(startDate, application.getLeaveStartDate());
        assertEquals(endDate, application.getLeaveEndDate());
        assertTrue(application.isApprovedByAll());
        assertEquals(Status.APPROVED, application.getStatus());
        assertTrue(application.isDeleted());
        assertTrue(application.getWorkOnMovedWorkingDays());
    }

    @Test
    void testWorkOnMovedWorkingDaysNullable() {
        LeaveApplication application = new LeaveApplication();
        assertNull(application.getWorkOnMovedWorkingDays());
    }

    @Test
    void testStatusEnum() {
        LeaveApplication application = new LeaveApplication();

        application.setStatus(Status.SUBMITTED);
        assertEquals(Status.SUBMITTED, application.getStatus());
        assertEquals("Iesniegts", application.getStatus().getStatus());

        application.setStatus(Status.REJECTED);
        assertEquals(Status.REJECTED, application.getStatus());
        assertEquals("Noraidīts", application.getStatus().getStatus());
    }
}