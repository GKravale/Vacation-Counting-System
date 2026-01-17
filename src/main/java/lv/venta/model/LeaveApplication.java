package lv.venta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "leave_application")
@Entity
public class LeaveApplication {

    // ATVAĻINĀJUMA_IESNIEGUMS

    //@Setter(value = AccessLevel.NONE)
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

    // @NotNull
    @Column(name = "application_date")
    private LocalDate applicationDate;

    @Column(name = "is_approved_by_all")
    private boolean isApprovedByAll;

    @ManyToOne
    @JoinColumn(name = "id_employee")
    private Employee employee;

    @Column(name = "status")
    private Status status;

    @OneToMany(mappedBy = "leaveApplication", cascade = CascadeType.ALL)
    private List<LeaveApplicationApproval> leaveApplicationApprovalList;

    @OneToMany(mappedBy = "leaveApplication", cascade = CascadeType.ALL)
    private List<SBLeaveApplicationApproval> sBLeaveApplicationApprovalList;
    
    @Column(name = "is_deleted")
	private boolean deleted = false;

    @Column(nullable = true)
    private Boolean workOnMovedWorkingDays;

    public LeaveApplication(LocalDate leaveStartDate, LocalDate leaveEndDate, LocalDate applicationDate,
                            boolean isApprovedByAll, Employee employee, Status status, boolean deleted) {
        setLeaveStartDate(leaveStartDate);
        setLeaveEndDate(leaveEndDate);
        setApplicationDate(applicationDate);
        setApprovedByAll(isApprovedByAll);
        setEmployee(employee);
        setStatus(status);
        setDeleted(deleted);
    }

}
