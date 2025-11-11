package lv.venta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "leave_application")
@Entity
public class LeaveApplication {

    // ATVAĻINĀJUMA_IESNIEGUMS

    @Setter(value = AccessLevel.NONE)
    @Id
    @Column(name = "id_leave_application")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int idLeaveApplication;

    @NotNull
    @Column(name = "leave_start_date")
    private LocalDate leaveStartDate;

    @NotNull
    @Column(name = "leave_end_date")
    private LocalDate leaveEndDate;

    @NotNull
    @Column(name = "application_date")
    private LocalDate applicationDate;

    @NotNull
    @Column(name = "is_approved_by_all")
    private boolean isApprovedByAll;

    @ManyToOne
    @JoinColumn(name = "id_employee")
    private Employee employee;

    @OneToOne(mappedBy = "leave_application")
    private LeaveApplicationApproval leaveApplicationApproval;

    @OneToOne(mappedBy = "science_base_leave_application")
    private SBLeaveApplicationApproval sBleaveApplicationApproval;

    public LeaveApplication(LocalDate leaveStartDate, LocalDate leaveEndDate, LocalDate applicationDate, boolean isApprovedByAll, Employee employee) {
        setLeaveStartDate(leaveStartDate);
        setLeaveEndDate(leaveEndDate);
        setApplicationDate(applicationDate);
        setApprovedByAll(isApprovedByAll);
        setEmployee(employee);
    }
}
