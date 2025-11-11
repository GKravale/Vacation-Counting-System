package lv.venta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@ToString
@Entity
@Table(name = "project_leave_order")
public class ProjectLeaveOrder {

    // ATVAĻINĀJUMU_RĪKOJUMS_PROJEKTIEM

    @Setter(value = AccessLevel.NONE)
    @Id
    @Column(name = "id_project_leave_order")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int idProjectLeaveOrder;

    @NotNull
    //TODO @Pattern(regexp = "")
    @Min(3)
    @Max(10)
    @Column(name = "order_nr")
    private int orderNr;

    @NotNull
    @Column(name = "order_date")
    private LocalDate orderDate;

    @NotNull
    @Min(1)
    @Max(20) // japarliecinas cik daudz var iznemt vienaa reizee
    @Column(name = "leave_days")
    private float leaveDays;

    @NotNull
    @Column(name = "period_start_date")
    private LocalDate periodStartDate;

    @NotNull
    @Column(name = "period_end_date")
    private LocalDate periodEndDate;

    @ManyToOne
    @JoinColumn(name = "id_project_employee")
    private ProjectEmployee projectEmployee;

    public ProjectLeaveOrder(int orderNr, LocalDate orderDate, float leaveDays, LocalDate periodStartDate, LocalDate periodEndDate, ProjectEmployee projectEmployee) {
        setOrderNr(orderNr);
        setOrderDate(orderDate);
        setLeaveDays(leaveDays);
        setPeriodStartDate(periodStartDate);
        setPeriodEndDate(periodEndDate);
        setProjectEmployee(projectEmployee);
    }
}
