package lv.venta.model;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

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
@Table(name = "project_employee")
@Entity
public class ProjectEmployee {

    // PROJEKTS_DARBINIEKS

	@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "id_project_employee")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idProjectEmployee;

    @ManyToOne
    @JoinColumn(name = "id_employee")
    @ToString.Exclude
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "id_project")
    @ToString.Exclude
    private Project project;

	@NotNull
	@Pattern(regexp = "[A-ZĒŪĪĻĶĢŠĀČŅ]{1}[a-zēūīļķģšāžčņ ]+")
	@Size(min = 3, max = 25)
	@Column(name = "position")
	private String position;

	@Column(name = "start_date")
	@NotNull
	private LocalDate startDate;

	@Column(name = "end_date")
	@NotNull
	private LocalDate endDate;

    @OneToMany(mappedBy = "project_employee", cascade = CascadeType.ALL)
    private List<ProjectLeaveOrder> projectLeaveOrderList;

    @OneToMany(mappedBy = "project_employee", cascade = CascadeType.ALL)
    private List<LeaveApplicationApproval> leaveApplicationApprovalList;


    public ProjectEmployee(Employee employee, Project project, String position,
                           LocalDate startDate, LocalDate endDate) {
		setEmployee(employee);
		setProject(project);
		setPosition(position);
		setStartDate(startDate);
		setEndDate(endDate);
	}

}
