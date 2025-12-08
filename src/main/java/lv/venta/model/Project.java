package lv.venta.model;

import java.time.LocalDate;
import java.util.Collection;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "project")
@Entity
public class Project {
	
	//@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "id_project")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idProject;
	
	@NotNull
	@Pattern(regexp = "[A-ZĀČĒĢĪĶĻŅŠŪŽa-zāčēģīķļņšū0-9/-]+")
	@Size(min = 3, max = 20)
	@Column(name = "title")
	private String title;
	
	@NotNull
	@Pattern(regexp = "[A-ZĀČĒĢĪĶĻŅŠŪŽa-zāčēģīķļņšū0-9/-]+")
	@Size(min = 3, max = 20)
	@Column(name = "number")
	private String number;
	
	@Column(name = "start_date")
	@NotNull
	private LocalDate startDate;
	
	@Column(name = "end_date")
	@NotNull
	private LocalDate endDate;

    @ManyToOne
    @JoinColumn(name = "id_employee")
    private Employee leaveApprover;

    @OneToMany(mappedBy = "project")
    @ToString.Exclude
    private Collection<ProjectEmployee> projectEmployees;
    
	@Column(name = "is_deleted")
	private boolean deleted = false;

	public Project(String title, String number, LocalDate startDate, LocalDate endDate, Employee leaveApprover, boolean deleted) {
		setTitle(title);
		setNumber(number);
		setStartDate(startDate);
		setEndDate(endDate);
		setLeaveApprover(leaveApprover);
		setDeleted(deleted);
	}
	
	

}
