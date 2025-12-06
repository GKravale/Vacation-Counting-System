package lv.venta.model;

import java.util.Collection;

import jakarta.persistence.CascadeType;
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
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "structural_unit")
@Entity
public class StructuralUnit {

	//@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "id_structural_unit")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idStructuralUnit;

	@NotNull
	@Pattern(regexp = "[A-ZĀČĒĢĪĶĻŅŠŪa-zāčēģīķļņšū ]+")
	@Size(min = 3, max = 20)
	@Column(name = "Title")
	private String title;

	@OneToMany(mappedBy = "structuralUnit")
	@ToString.Exclude
	private Collection<ScienceBase> scienceBase;
	
	@Column(name = "is_deleted")
	private boolean deleted = false;

	public StructuralUnit(String title, boolean deleted) {
		setTitle(title);
		setDeleted(deleted);
	}

}
