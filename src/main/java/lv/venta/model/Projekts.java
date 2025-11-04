package lv.venta.model;

import java.time.LocalDate;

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
@Table(name = "Projekts")
@Entity
public class Projekts {
	
	@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "idProjekts")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idProjekts;
	
	@NotNull
	@Pattern(regexp = "[A-ZĀČĒĢĪĶĻŅŠŪa-zāčēģīķļņšū0-9/-]+")
	@Size(min = 3, max = 20)
	@Column(name = "Nosaukums")
	private String nosaukums;
	
	@NotNull
	@Pattern(regexp = "[A-ZĀČĒĢĪĶĻŅŠŪa-zāčēģīķļņšū0-9/-]+")
	@Size(min = 3, max = 20)
	@Column(name = "Numurs")
	private String numurs;
	
	@Column(name = "SakumaDatums")
	@NotNull
	private LocalDate sakumaDatums;
	
	@Column(name = "BeiguDatums")
	@NotNull
	private LocalDate beiguDatums;
	
	@ManyToOne
	@JoinColumn(name = "idDarbinieks")
	private Darbinieks idDarbinieks;
	
	@ManyToOne
	@JoinColumn(name = "idProjekti_Darbinieki")
	private Projekti_Darbinieki idProjekti_Darbinieki;

	public Projekts(String nosaukums, String numurs, LocalDate sakumaDatums, LocalDate beiguDatums, Darbinieks idDarbinieks) {
		setNosaukums(nosaukums);
		setNumurs(numurs);
		setSakumaDatums(sakumaDatums);
		setBeiguDatums(beiguDatums);
		setIdDarbinieks(idDarbinieks);
	}
	
	

}
