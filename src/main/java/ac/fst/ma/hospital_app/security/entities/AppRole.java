package ac.fst.ma.hospital_app.security.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class AppRole {
	@Id
private String role;
}
