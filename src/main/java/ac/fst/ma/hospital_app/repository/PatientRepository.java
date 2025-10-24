package ac.fst.ma.hospital_app.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import ac.fst.ma.hospital_app.entities.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long>{

	Page<Patient> findByNomContainsIgnoreCaseOrPrenomContainsIgnoreCase(String nom,String prenom, Pageable pageable);
}
