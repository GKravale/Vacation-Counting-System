package lv.venta.model;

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
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name = "Darbinieks")
@Entity
public class Darbinieks {
	
	@Setter(value = AccessLevel.NONE)
	@Id
	@Column(name = "idDarbinieks")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idDarbinieks;
	
	@NotNull
	@Pattern(regexp = "[A-ZĒŪĪĻĶĢŠĀČŅ]{1}[a-zēūīļķģšāžčņ]+")
	@Size(min = 3, max = 20)
	@Column(name = "Vards")
	private String vards;
	
	@NotNull
	@Pattern(regexp = "[A-ZĒŪĪĻĶĢŠĀČŅ]{1}[a-zēūīļķģšāžčņ]+")
	@Size(min = 3, max = 20)
	@Column(name = "Uzvards")
	private String uzvards;
	
	@ManyToOne
	@JoinColumn(name = "idNodalas")
	private Nodalas idNodala;
	
	@OneToMany(mappedBy = "darbinieks")
	@ToString.Exclude
	private Projekts projekts;

	public Darbinieks(String vards, String uzvards, Nodalas idNodala) {
		setVards(vards);
		setUzvards(uzvards);
		setIdNodala(idNodala);
	}
	
	

}
