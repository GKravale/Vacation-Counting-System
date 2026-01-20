package lv.venta.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class SBLeaveCalculationTest {

    private ScienceBaseElection scienceBaseElection;

    @BeforeEach
    void setUp() {
        Department department = new Department("IT nodaļa", false);
        Employee employee = new Employee("Jānis", "Bērziņš", department,
                "janis@example.com", false);
        Employee approver = new Employee("Anna", "Kalniņa", department,
                "anna@example.com", false);
        StructuralUnit structuralUnit = new StructuralUnit("Ķīmijas fakultāte", false);
        ScienceBase scienceBase = new ScienceBase("Ķīmijas institūts", structuralUnit, approver, false);
        scienceBaseElection = new ScienceBaseElection(scienceBase, employee,
                LocalDate.of(2025, 1, 1), LocalDate.of(2026, 12, 31), false);
    }

    @Test
    void testConstructorWithAllParameters() {
        float totalDays = 30.0f;
        float remainingDays = 25.0f;

        SBLeaveCalculation calculation = new SBLeaveCalculation(
                totalDays, remainingDays, scienceBaseElection, false
        );

        assertEquals(totalDays, calculation.getTotalLeaveDays());
        assertEquals(remainingDays, calculation.getRemainingLeaveDays());
        assertEquals(scienceBaseElection, calculation.getScienceBaseElection());
        assertFalse(calculation.isDeleted());
    }

    @Test
    void testNoArgsConstructor() {
        SBLeaveCalculation calculation = new SBLeaveCalculation();
        assertNotNull(calculation);
    }

    @Test
    void testSettersAndGetters() {
        SBLeaveCalculation calculation = new SBLeaveCalculation();
        float totalDays = 40.5f;
        float remainingDays = 18.5f;

        calculation.setTotalLeaveDays(totalDays);
        calculation.setRemainingLeaveDays(remainingDays);
        calculation.setScienceBaseElection(scienceBaseElection);
        calculation.setDeleted(true);

        assertEquals(totalDays, calculation.getTotalLeaveDays());
        assertEquals(remainingDays, calculation.getRemainingLeaveDays());
        assertEquals(scienceBaseElection, calculation.getScienceBaseElection());
        assertTrue(calculation.isDeleted());
    }

    @Test
    void testBoundaryValues() {
        SBLeaveCalculation calculation = new SBLeaveCalculation();

        calculation.setTotalLeaveDays(0.0f);
        calculation.setRemainingLeaveDays(100.0f);

        assertEquals(0.0f, calculation.getTotalLeaveDays());
        assertEquals(100.0f, calculation.getRemainingLeaveDays());
    }
}