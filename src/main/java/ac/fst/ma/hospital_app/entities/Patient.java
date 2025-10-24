package ac.fst.ma.hospital_app.entities;

import java.util.*;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;
@Entity
@Table(name="PATIENTS")
@Data @NoArgsConstructor @AllArgsConstructor @ToString @Builder
public class Patient {
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;   //car si on fait long il supporte pas les valeurs null lors de l'instantiation
@NotEmpty
@Size(min=4,max=10)
private String nom;
private String prenom;
@Temporal(TemporalType.DATE)
@DateTimeFormat(pattern = "yyyy-MM-dd")
private Date dateNaissance;
@DecimalMin("100")
private int score;
private boolean malade;

}
