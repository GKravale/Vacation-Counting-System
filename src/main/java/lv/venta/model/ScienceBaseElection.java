package lv.venta.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
	
	@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "id_science_base_election")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idScienceBaseElection;
	
	private ScienceBase scienceBase;
	
	private Employee employee;
	
	@Column(name = "start_date")
	@NotNull
	private LocalDate startDate;

	@Column(name = "end_date")
	@NotNull
	private LocalDate endDate;

	public ScienceBaseElection(ScienceBase scienceBase, Employee employee, LocalDate startDate, LocalDate endDate) {
		setScienceBase(scienceBase);
		setEmployee(employee);
		setStartDate(startDate);
		setEndDate(endDate);
	}
	
	

}
