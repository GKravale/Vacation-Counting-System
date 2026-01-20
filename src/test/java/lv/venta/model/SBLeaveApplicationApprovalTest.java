package lv.venta.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class SBLeaveApplicationApprovalTest {

    private Employee approver;
    private Employee applicant;
    private Department department;
    private LeaveApplication leaveApplication;
    private ScienceBaseElection scienceBaseElection;

    @BeforeEach
    void setUp() {
        department = new Department("IT nodaļa", false);
        approver = new Employee("Anna", "Kalniņa", department,
                "anna@example.com", false);
        applicant = new Employee("Pēteris", "Liepa", department,
                "peteris@example.com", false);
        StructuralUnit structuralUnit = new StructuralUnit("Fizikas fakultāte", false);
        ScienceBase scienceBase = new ScienceBase("Fizikas institūts", structuralUnit, approver, false);
        scienceBaseElection = new ScienceBaseElection(scienceBase, applicant,
                LocalDate.of(2025, 1, 1), LocalDate.of(2026, 12, 31), false);
        leaveApplication = new LeaveApplication(
                LocalDate.of(2026, 6, 1), LocalDate.of(2026, 6, 10),
                LocalDate.of(2026, 5, 15), false, applicant, Status.PENDING_APPROVAL, false
        );
    }

    @Test
    void testConstructorWithAllParameters() {
        LocalDate approvalDate = LocalDate.now();

        SBLeaveApplicationApproval approval = new SBLeaveApplicationApproval(
                approvalDate, true, approver, leaveApplication, scienceBaseElection, false
        );

        assertEquals(approvalDate, approval.getApprovalDate());
        assertTrue(approval.isApproved());
        assertEquals(approver, approval.getApprover());
        assertEquals(leaveApplication, approval.getLeaveApplication());
        assertEquals(scienceBaseElection, approval.getScienceBaseElection());
        assertFalse(approval.isDeleted());
    }

    @Test
    void testNoArgsConstructor() {
        SBLeaveApplicationApproval approval = new SBLeaveApplicationApproval();
        assertNotNull(approval);
    }

    @Test
    void testRejectionReason() {
        SBLeaveApplicationApproval approval = new SBLeaveApplicationApproval();
        String reason = "Nav pieejams šajā periodā";

        approval.setRejectionReason(reason);
        approval.setApproved(false);

        assertEquals(reason, approval.getRejectionReason());
        assertFalse(approval.isApproved());
    }

    @Test
    void testSettersAndGetters() {
        SBLeaveApplicationApproval approval = new SBLeaveApplicationApproval();
        LocalDate date = LocalDate.now();

        approval.setApprovalDate(date);
        approval.setApproved(false);
        approval.setApprover(approver);
        approval.setDeleted(true);

        assertEquals(date, approval.getApprovalDate());
        assertFalse(approval.isApproved());
        assertEquals(approver, approval.getApprover());
        assertTrue(approval.isDeleted());
    }
}