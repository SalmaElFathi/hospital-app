package ac.fst.ma.hospital_app.security.entities;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.*;
import java.util.*;
@Entity 
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class AppUser {
@Id
private String userId;
@Column(unique=true)
private String username;
private String password;
private String email;
@ManyToMany(fetch=FetchType.EAGER)
private List<AppRole> roles;
}
