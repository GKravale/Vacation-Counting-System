package lv.venta.model;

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
@Table(name = "Strukturvieniba")
@Entity
public class Strukturvieniba {
	
	@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "idStrukturvienibas")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idStrukturvieniba;
	
	@NotNull
	@Pattern(regexp = "[A-ZĀČĒĢĪĶĻŅŠŪa-zāčēģīķļņšū ]+")
	@Size(min = 3, max = 20)
	@Column(name = "Nosaukums")
	private String nosaukums;
	
	@OneToMany(mappedBy = "idStrukturvieniba")
	@ToString.Exclude
	private ZinatnesBaze zinatnesBaze;

	public Strukturvieniba(String nosaukums) {
		setNosaukums(nosaukums);
	}
	
	

}
