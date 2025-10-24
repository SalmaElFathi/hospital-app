package ac.fst.ma.hospital_app.security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ac.fst.ma.hospital_app.security.entities.AppRole;

public interface AppRoleRepository extends JpaRepository<AppRole,String>{

}
