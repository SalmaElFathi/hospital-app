package ac.fst.ma.hospital_app.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ac.fst.ma.hospital_app.security.entities.AppUser;

public interface AppUserRepository extends JpaRepository<AppUser,String>{
public AppUser findByUsername(String username);
}
