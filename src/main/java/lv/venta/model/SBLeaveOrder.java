package lv.venta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@ToString
@Entity
@Table(name = "science_base_leave_order")
public class SBLeaveOrder {

    // ATVAĻINĀJUMA_RĪKOJUMI_ZIN_BĀZEI

    @Setter(value = AccessLevel.NONE)
    @Id
    @Column(name = "id_science_base_leave_order")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int idSBLeaveOrder;

    @NotNull
    //TODO @Pattern(regexp = "[A-Z/0-9\\-]")
    @Min(3)
    @Max(10)
    @Column(name = "order_nr")
    private int orderNr;

    @NotNull
    @Column(name = "order_date")
    private LocalDate orderDate;

    @NotNull
    @Min(1)
    @Max(56)
    @Column(name = "leave_days")
    private float leaveDays;

    @NotNull
    @Column(name = "period_start_date")
    private LocalDate periodStartDate;

    @NotNull
    @Column(name = "period_end_date")
    private LocalDate periodEndDate;

    @ManyToOne
    @JoinColumn(name = "id_science_base_election")
    private ScienceBaseElection scienceBaseElection;

    public SBLeaveOrder(int orderNr, LocalDate orderDate, float leaveDays, LocalDate periodStartDate, LocalDate periodEndDate, ScienceBaseElection scienceBaseElection) {
        setOrderNr(orderNr);
        setOrderDate(orderDate);
        setLeaveDays(leaveDays);
        setPeriodStartDate(periodStartDate);
        setPeriodEndDate(periodEndDate);
        setScienceBaseElection(scienceBaseElection);
    }
}
