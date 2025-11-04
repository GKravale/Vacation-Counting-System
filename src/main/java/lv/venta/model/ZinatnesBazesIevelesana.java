package lv.venta.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "ZinatnesBazesIevelesana")
@Entity
public class ZinatnesBazesIevelesana {
	
	@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "idZinatnesBazesIevelesana")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idZinatnesBazesIevelesana;
	
	private ZinatnesBaze idZinatnesBaze;
	
	private Darbinieks idDarbinieks;
	
	@Column(name = "SakumaLaiks")
	@NotNull
	private LocalDate sakumaLaiks;

	@Column(name = "BeiguLaiks")
	@NotNull
	private LocalDate beiguLaiks;

	public ZinatnesBazesIevelesana(ZinatnesBaze idZinatnesBaze, Darbinieks idDarbinieks, LocalDate sakumaLaiks, LocalDate beiguLaiks) {
		setIdZinatnesBaze(idZinatnesBaze);
		setIdDarbinieks(idDarbinieks);
		setSakumaLaiks(sakumaLaiks);
		setBeiguLaiks(beiguLaiks);
	}
	
	

}
