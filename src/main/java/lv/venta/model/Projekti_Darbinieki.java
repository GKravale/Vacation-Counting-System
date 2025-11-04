package lv.venta.model;

import java.time.LocalDate;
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
@Table(name = "Projekti_Darbinieki")
@Entity
public class Projekti_Darbinieki {

	@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "idProjekti_Darbinieki")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idProjekti_Darbinieki;

	@OneToMany(mappedBy = "idProjekti_Darbinieki")
	@ToString.Exclude
	private Collection<Darbinieks> idDarbinieks;

	@OneToMany(mappedBy = "idProjekti_Darbinieki")
	@ToString.Exclude
	private Collection<Projekts> idProjekts;

	@NotNull
	@Pattern(regexp = "[A-ZĒŪĪĻĶĢŠĀČŅ]{1}[a-zēūīļķģšāžčņ ]+")
	@Size(min = 3, max = 25)
	@Column(name = "Amats")
	private String amats;

	@Column(name = "SakumaLaiks")
	@NotNull
	private LocalDate sakumaLaiks;

	@Column(name = "BeiguLaiks")
	@NotNull
	private LocalDate beiguLaiks;

	public Projekti_Darbinieki(Collection<Darbinieks> idDarbinieks, Collection<Projekts> idProjekts, String amats,
			LocalDate sakumaLaiks, LocalDate beiguLaiks) {
		setIdDarbinieks(idDarbinieks);
		setIdProjekts(idProjekts);
		setAmats(amats);
		setSakumaLaiks(sakumaLaiks);
		setBeiguLaiks(beiguLaiks);
	}

}
