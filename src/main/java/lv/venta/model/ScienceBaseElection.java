package lv.venta.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "science_base_election")
@Entity
public class ScienceBaseElection {

	// @Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "id_science_base_election")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idScienceBaseElection;
	
	@ManyToOne
	@JoinColumn(name = "id_science_base")
	private ScienceBase scienceBase;
	
	@ManyToOne
	@JoinColumn(name = "id_employee")
	private Employee employee;
	
	@Column(name = "start_date")
	@NotNull
	private LocalDate startDate;

	@Column(name = "end_date")
	@NotNull
	private LocalDate endDate;

    @OneToMany(mappedBy = "scienceBaseElection")
    private List<SBLeaveCalculation> sbLeaveCalculationList;

    @OneToMany(mappedBy = "scienceBaseElection", cascade = CascadeType.ALL)
    private List<SBLeaveApplicationApproval> sBLeaveApplicationApprovalList;

    @Column(name = "is_deleted")
    private boolean deleted = false;

	public ScienceBaseElection(ScienceBase scienceBase, Employee employee, LocalDate startDate, LocalDate endDate, boolean deleted) {
		setScienceBase(scienceBase);
		setEmployee(employee);
		setStartDate(startDate);
		setEndDate(endDate);
		setDeleted(deleted);
	}
}
