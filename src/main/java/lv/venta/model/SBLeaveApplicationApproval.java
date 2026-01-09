package lv.venta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(
        name = "science_base_leave_application_approval",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {
                        "id_leave_application",
                        "id_employee"
                }
        )
)
@Entity
public class SBLeaveApplicationApproval {

    // IESNIEGUMA_SASKAŅOJUMS_ZIN_BĀZEI

    // @Setter(value = AccessLevel.NONE)
    @Id
    @Column(name = "id_leave_application_approval")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int idSBLeaveApplicationApproval;

    // @NotNull
    @Column(name = "approval_date")
    private LocalDate approvalDate;

    @NotNull
    @Column(name = "is_approved")
    private boolean isApproved;

    @ManyToOne
    @JoinColumn(name = "id_employee")
    private Employee approver;

    @ManyToOne
    @JoinColumn(name = "id_leave_application")
    private LeaveApplication leaveApplication;

    @ManyToOne
    @JoinColumn(name = "id_science_base_election")
    private ScienceBaseElection scienceBaseElection;

    @Column(name = "rejection_reason")
    @Size(max = 500)
    private String rejectionReason;
    
    @Column(name = "is_deleted")
	private boolean deleted = false;

    public SBLeaveApplicationApproval(LocalDate approvalDate, boolean isApproved, Employee approver,
                                      LeaveApplication leaveApplication, ScienceBaseElection scienceBaseElection, boolean deleted) {
        setApprovalDate(approvalDate);
        setApproved(isApproved);
        setApprover(approver);
        setLeaveApplication(leaveApplication);
        setScienceBaseElection(scienceBaseElection);
        setDeleted(deleted);
    }
}
