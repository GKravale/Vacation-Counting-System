package lv.venta.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "ZinatnesBaze")
@Entity
public class ZinatnesBaze {
	
	@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "idZinatnesBaze")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idZinatnesBaze;
	
	@NotNull
	@Pattern(regexp = "[A-ZĀČĒĢĪĶĻŅŠŪa-zāčēģīķļņšū ]+")
	@Size(min = 3, max = 20)
	@Column(name = "AmataNosaukums")
	private String amataNosaukums;
	
	@ManyToOne
	@JoinColumn(name = "idStrukturvieniba")
	private Strukturvieniba idStrukturvieniba;
	
	private Darbinieks idDarbinieks;

	public ZinatnesBaze(String amataNosaukums, Strukturvieniba idStrukturvieniba) {
		setAmataNosaukums(amataNosaukums);
		setIdStrukturvieniba(idStrukturvieniba);
	}
	
	

}
