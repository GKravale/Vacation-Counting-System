package lv.venta.model;

import java.util.Collection;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "science_base")
@Entity
public class ScienceBase {
	
	//@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "id_science_base")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idScienceBase;
	
	@NotNull
	@Pattern(regexp = "[A-ZĀČĒĢĪĶĻŅŠŪŽa-zāčēģīķļņšū ]+")
	@Size(min = 3, max = 20)
	@Column(name = "position_title")
	private String positionTitle;
	
	@ManyToOne
	@JoinColumn(name = "id_structural_unit")
	private StructuralUnit structuralUnit;
	
	@ManyToOne
	@JoinColumn(name = "id_approver")
	private Employee approver;
	
	@OneToMany(mappedBy = "scienceBase", cascade = CascadeType.REMOVE)
	@ToString.Exclude
	private Collection<ScienceBaseElection> scienceBaseElection;

	@Column(name = "is_deleted")
	private boolean deleted = false;
	
	public ScienceBase(String positionTitle, StructuralUnit structuralUnit, Employee approver, boolean deleted) {
		setPositionTitle(positionTitle);
		setStructuralUnit(structuralUnit);
		setApprover(approver);
		setDeleted(deleted);
	}
	
	

}
