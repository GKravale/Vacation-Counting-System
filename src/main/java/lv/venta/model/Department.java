package lv.venta.model;

import java.util.Collection;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
@Table(name = "department")
@Entity
public class Department {

	// NODAĻA
	@NotNull
	// @Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "id_department")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idDepartment;

	@NotNull
	@Pattern(regexp = "[A-ZĒŪĪĻĶĢŠĀČŅŽa-zēūīļķģšāžčņ ]+")
	@Size(min = 3, max = 30)
	@Column(name = "title")
	private String title;

	@OneToMany(mappedBy = "department")
	@ToString.Exclude
	private Collection<Employee> employees;

	@Column(name = "is_deleted")
	private boolean deleted = false;

	public Department(String title, boolean deleted) {
		setTitle(title);
		setDeleted(deleted);
	}

}
