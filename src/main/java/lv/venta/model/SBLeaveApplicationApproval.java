package lv.venta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "science_base_leave_application_approval")
@Entity
public class SBLeaveApplicationApproval {

    // IESNIEGUMA_SASKAŅOJUMS_ZIN_BĀZEI

    @Setter(value = AccessLevel.NONE)
    @Id
    @Column(name = "id_leave_application_approval")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int idSBLeaveApplicationApproval;

    @Column(name = "approval_date")
    @NotNull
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

    // TODO OneToMany?
    // TODO iDZinātnesBāzesIevēlēšana


    public SBLeaveApplicationApproval(LocalDate approvalDate, boolean isApproved, Employee approver, LeaveApplication leaveApplication) {
        setApprovalDate(approvalDate);
        setApproved(isApproved);
        setApprover(approver);
        setLeaveApplication(leaveApplication);
    }
}
