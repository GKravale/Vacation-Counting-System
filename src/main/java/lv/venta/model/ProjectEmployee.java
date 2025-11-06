package lv.venta.model;

import java.time.LocalDate;
import java.util.Collection;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "ProjectEmployee")
@Entity
public class ProjectEmployee {

    // PROJEKTS_DARBINIEKS

	@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "idProjectEmployee")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idProjectEmployee;

    @ManyToOne
    @JoinColumn(name = "IdEmployee")
    @ToString.Exclude
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "IdProject")
    @ToString.Exclude
    private Project project;

	@NotNull
	@Pattern(regexp = "[A-ZĒŪĪĻĶĢŠĀČŅ]{1}[a-zēūīļķģšāžčņ ]+")
	@Size(min = 3, max = 25)
	@Column(name = "Position")
	private String position;

	@Column(name = "StartDate")
	@NotNull
	private LocalDate startDate;

	@Column(name = "EndDate")
	@NotNull
	private LocalDate endDate;

	public ProjectEmployee(Employee employee, Project project, String position,
                           LocalDate startDate, LocalDate endDate) {
		setEmployee(employee);
		setProject(project);
		setPosition(position);
		setStartDate(startDate);
		setEndDate(endDate);
	}

}
