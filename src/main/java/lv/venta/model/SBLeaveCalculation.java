package lv.venta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@ToString
@Entity
@Table(name = "science_base_leave_calculation")
public class SBLeaveCalculation {

    // ATVAĻINĀJUMU_APRĒĶINS_ZIN_BĀZEI

    // @Setter(value = AccessLevel.NONE)
    @Id
    @Column(name = "id_science_base_leave_calculation")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int idSBLeaveCalculation;

    @NotNull
    @Min(0)
    @Max(100)
    @Column(name = "total_leave_days")
    private float totalLeaveDays;

    @NotNull
    @Min(0)
    @Max(100)
    @Column(name = "remaining_leave_days")
    private float remainingLeaveDays;

    @ManyToOne
    @JoinColumn(name = "id_science_base_election")
    private ScienceBaseElection scienceBaseElection;
    
    @Column(name = "is_deleted")
	private boolean deleted = false;

    public SBLeaveCalculation(float totalLeaveDays, float remainingLeaveDays, ScienceBaseElection scienceBaseElection, boolean deleted) {
        setTotalLeaveDays(totalLeaveDays);
        setRemainingLeaveDays(remainingLeaveDays);
        setScienceBaseElection(scienceBaseElection);
        setDeleted(deleted);
    }

}
