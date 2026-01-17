package lv.venta.model;

import java.util.Collection;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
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
@Table(name = "employee")
@Entity
public class Employee {

    // DARBINIEKS
	
	// @Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "id_employee")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idEmployee;
	
	@NotNull
	@Pattern(regexp = "[A-ZĒŪĪĻĶĢŠĀČŅŽ]{1}[a-zēūīļķģšāžčņ ]+([A-ZĒŪĪĻĶĢŠĀČŅŽ]{1}[a-zēūīļķģšāžčņ ]+)*?")
	@Size(min = 3, max = 30)
	@Column(name = "name")
	private String name;
	
	@NotNull
	@Pattern(regexp = "[A-ZĒŪĪĻĶĢŠĀČŅŽ]{1}[a-zēūīļķģšāžčņ ]+([A-ZĒŪĪĻĶĢŠĀČŅŽ]{1}[a-zēūīļķģšāžčņ ]+)*?")
	@Size(min = 3, max = 30)
	@Column(name = "surname")
	private String surname;

    @ManyToOne
    @JoinColumn(name = "id_department")
    private Department department;
	
	@OneToMany(mappedBy = "leaveApprover")
	@ToString.Exclude
	private Collection<Project> projects;
	
	@OneToMany(mappedBy = "employee")
	@ToString.Exclude
    private Collection<ProjectEmployee> projectEmployee;


    @OneToMany(mappedBy = "employee")
    @ToString.Exclude
    private List<LeaveApplication> leaveApplications;

    @OneToMany(mappedBy = "approver")
    @ToString.Exclude
    private List<LeaveApplicationApproval> leaveApplicationApprovalList;

    @OneToMany(mappedBy = "approver")
    @ToString.Exclude
    private List<SBLeaveApplicationApproval> sbLeaveApplicationApprovalList;
    
    @OneToMany(mappedBy = "approver")
    @ToString.Exclude
    private Collection<ScienceBase> scienceBase;
    
    @OneToMany(mappedBy = "employee")
    @ToString.Exclude
    private Collection<ScienceBaseElection> scienceBaseElection;

    @Column(name = "is_deleted")
	private boolean deleted = false;
    
    @OneToOne(mappedBy = "employee")
    @ToString.Exclude
    private MyUser user;
    
    @NotNull
	@Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")
	@Column(name = "Epasts")
	private String epasts;

    @Column(name = "pamata_amats")
    @Pattern(regexp = "^[A-Za-zĀČĒĢĪĶĻŅŠŪŽāčēģīķļņšūž /\\-]+$")
    @Size(min = 3, max = 50)
    private String pamataAmats;

	public Employee(String name, String surname, Department department, String epasts, boolean deleted) {
		setName(name);
		setSurname(surname);
		setDepartment(department);
		setEpasts(epasts);
		setDeleted(deleted);
	}
	
	

}
