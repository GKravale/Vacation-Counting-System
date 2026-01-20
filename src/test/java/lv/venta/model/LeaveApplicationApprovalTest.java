package lv.venta.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class LeaveApplicationApprovalTest {

    private Employee approver;
    private Employee applicant;
    private Department department;
    private LeaveApplication leaveApplication;
    private ProjectEmployee projectEmployee;
    private Project project;

    @BeforeEach
    void setUp() {
        department = new Department("IT nodaļa", false);
        approver = new Employee("Anna", "Kalniņa", department,
                "anna@example.com", false);
        applicant = new Employee("Pēteris", "Liepa", department,
                "peteris@example.com", false);
        project = new Project("Projekts A", "PROJ-01", LocalDate.of(2025, 1, 1),
                LocalDate.of(2026, 12, 31), approver, false);
        projectEmployee = new ProjectEmployee(applicant, project, "Vadītājs",
                LocalDate.of(2025, 1, 1), LocalDate.of(2026, 12, 31), false);
        leaveApplication = new LeaveApplication(
                LocalDate.of(2026, 6, 1), LocalDate.of(2026, 6, 10),
                LocalDate.of(2026, 5, 15), false, applicant, Status.PENDING_APPROVAL, false
        );
    }

    @Test
    void testConstructorWithAllParameters() {
        LocalDate approvalDate = LocalDate.now();

        LeaveApplicationApproval approval = new LeaveApplicationApproval(
                approvalDate, true, approver, leaveApplication, projectEmployee, false
        );

        assertEquals(approvalDate, approval.getApprovalDate());
        assertTrue(approval.isApproved());
        assertEquals(approver, approval.getApprover());
        assertEquals(leaveApplication, approval.getLeaveApplication());
        assertEquals(projectEmployee, approval.getProjectEmployee());
        assertFalse(approval.isDeleted());
    }

    @Test
    void testNoArgsConstructor() {
        LeaveApplicationApproval approval = new LeaveApplicationApproval();
        assertNotNull(approval);
    }

    @Test
    void testRejectionReason() {
        LeaveApplicationApproval approval = new LeaveApplicationApproval();
        String reason = "Nepietiekams atvaļinājuma dienu skaits";

        approval.setRejectionReason(reason);
        approval.setApproved(false);

        assertEquals(reason, approval.getRejectionReason());
        assertFalse(approval.isApproved());
    }

    @Test
    void testSettersAndGetters() {
        LeaveApplicationApproval approval = new LeaveApplicationApproval();
        LocalDate date = LocalDate.now();

        approval.setApprovalDate(date);
        approval.setApproved(true);
        approval.setApprover(approver);
        approval.setDeleted(true);

        assertEquals(date, approval.getApprovalDate());
        assertTrue(approval.isApproved());
        assertEquals(approver, approval.getApprover());
        assertTrue(approval.isDeleted());
    }
}