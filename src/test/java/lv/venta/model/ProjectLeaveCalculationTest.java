package lv.venta.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ProjectLeaveCalculationTest {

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
        float totalDays = 28.0f;
        float remainingDays = 20.0f;

        ProjectLeaveCalculation calculation = new ProjectLeaveCalculation(
                totalDays, remainingDays, projectEmployee, false
        );

        assertEquals(totalDays, calculation.getTotalLeaveDays());
        assertEquals(remainingDays, calculation.getRemainingLeaveDays());
        assertEquals(projectEmployee, calculation.getProjectEmployee());
        assertFalse(calculation.isDeleted());
    }

    @Test
    void testNoArgsConstructor() {
        ProjectLeaveCalculation calculation = new ProjectLeaveCalculation();
        assertNotNull(calculation);
    }

    @Test
    void testSettersAndGetters() {
        ProjectLeaveCalculation calculation = new ProjectLeaveCalculation();
        float totalDays = 35.5f;
        float remainingDays = 15.5f;

        calculation.setTotalLeaveDays(totalDays);
        calculation.setRemainingLeaveDays(remainingDays);
        calculation.setProjectEmployee(projectEmployee);
        calculation.setDeleted(true);

        assertEquals(totalDays, calculation.getTotalLeaveDays());
        assertEquals(remainingDays, calculation.getRemainingLeaveDays());
        assertEquals(projectEmployee, calculation.getProjectEmployee());
        assertTrue(calculation.isDeleted());
    }

    @Test
    void testBoundaryValues() {
        ProjectLeaveCalculation calculation = new ProjectLeaveCalculation();

        calculation.setTotalLeaveDays(0.0f);
        calculation.setRemainingLeaveDays(100.0f);

        assertEquals(0.0f, calculation.getTotalLeaveDays());
        assertEquals(100.0f, calculation.getRemainingLeaveDays());
    }
}