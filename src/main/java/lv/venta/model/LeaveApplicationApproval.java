package lv.venta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "leave_application_approval")
@Entity
public class LeaveApplicationApproval {

    // IESNIEGUMA_SASKAŅOJUMS

    @Setter(value = AccessLevel.NONE)
    @Id
    @Column(name = "id_leave_application_approval")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int idLeaveApplicationApproval;

    @NotNull
    @Column(name = "approval_date")
    private LocalDate approvalDate;

    @NotNull
    @Column(name = "is_approved")
    private boolean isApproved;

    @ManyToOne
    @JoinColumn(name = "id_employee")
    private Employee approver;

    @OneToOne // TODO japarliecinas vai tiesam OneToOne vai ManyToOne
    @JoinColumn(name = "id_leave_application")
    private LeaveApplication leaveApplication;

    @ManyToOne
    @JoinColumn(name = "id_project_employee")
    private ProjectEmployee projectEmployee;

    public LeaveApplicationApproval(LocalDate approvalDate, boolean isApproved, Employee approver, LeaveApplication leaveApplication, ProjectEmployee projectEmployee) {
        setApprovalDate(approvalDate);
        setApproved(isApproved);
        setApprover(approver);
        setLeaveApplication(leaveApplication);
        setProjectEmployee(projectEmployee);
    }
}
