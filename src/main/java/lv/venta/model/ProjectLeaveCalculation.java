package lv.venta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@ToString
@Entity
@Table(name = "project_leave_calculation")
public class ProjectLeaveCalculation {

    @Setter(value = AccessLevel.NONE)
    @Id
    @Column(name = "id_project_leave_calculation")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int idProjectLeaveCalculation;

    @NotNull
    @Min(0)
    @Max(100)
    @Column(name = "total_leave_days")
    private int totalLeaveDays;

    @NotNull
    @Min(0)
    @Max(100)
    @Column(name = "remaining_leave_days")
    private int remainingLeaveDays;

    @ManyToOne
    @JoinColumn(name = "project_employee")
    private ProjectEmployee projectEmployee;

    public ProjectLeaveCalculation(int totalLeaveDays, int remainingLeaveDays, ProjectEmployee projectEmployee) {
        setTotalLeaveDays(totalLeaveDays);
        setRemainingLeaveDays(remainingLeaveDays);
        setProjectEmployee(projectEmployee);
    }
}
