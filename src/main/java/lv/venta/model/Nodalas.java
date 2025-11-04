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
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "Nodalas")
@Entity
public class Nodalas {
	
	@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "idNodalas")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idNodalas;
	
	@NotNull
	@Pattern(regexp = "[A-ZĒŪĪĻĶĢŠĀČŅa-zēūīļķģšāžčņ ]+")
	@Size(min = 3, max = 30)
	@Column(name = "Nosaukums")
	private String nosaukums;
	
	@OneToMany(mappedBy = "idNodala")
	@ToString.Exclude
	private Collection<Darbinieks> darbinieks;

	public Nodalas(String nosaukums) {
		setNosaukums(nosaukums);
	}
	
	

}
