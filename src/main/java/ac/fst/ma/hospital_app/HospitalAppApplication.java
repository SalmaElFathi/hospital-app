package ac.fst.ma.hospital_app;
import java.util.Date;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;

import ac.fst.ma.hospital_app.entities.Patient;
import ac.fst.ma.hospital_app.repository.PatientRepository;
import ac.fst.ma.hospital_app.security.service.AccountService;

@SpringBootApplication
public class HospitalAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalAppApplication.class, args);
	}

	
	//@Bean
	 CommandLineRunner commandLineRunner(JdbcUserDetailsManager jdbcUserDetailsManager ) {
		 PasswordEncoder passwordEncoder=passwordEncoder();
		 return args->{
			 UserDetails u2=jdbcUserDetailsManager.loadUserByUsername("user2");
			 if(u2==null) {
			
			 jdbcUserDetailsManager.createUser(
					    User.withUsername("user2")
					        .password(passwordEncoder.encode("1234"))  
					        .roles("USER")                          
					        .build()
					);	 
			 }
			 UserDetails u3=jdbcUserDetailsManager.loadUserByUsername("user3");
			 if(u2==null) {
				 jdbcUserDetailsManager.createUser(
						    User.withUsername("user3")
						        .password(passwordEncoder.encode("1234"))  
						        .roles("USER")                          
						        .build()
						);
				 
			 }
			 UserDetails admin=jdbcUserDetailsManager.loadUserByUsername("admin");
				if(admin==null) {
					jdbcUserDetailsManager.createUser(
				
							    User.withUsername("admin")
							        .password(passwordEncoder.encode("1234"))  
							        .roles("ADMIN","USER")                          
							        .build()
							);		}

		 };
	 }
	
	
	
	//commandLineRunner est une interface fonctionnelle contenant une seule methode run 
	//si on declare patient repository dans la methode il fait l injection de dependance automatiquement 

	@Bean      
	 CommandLineRunner start(PatientRepository patientRepository) {
//		return new CommandLineRunner() {
//
//			@Override
//			public void run(String... args) throws Exception {
//				
//			}
//			
//		}
		return args->{
			// on peut utilser no args constructor ou all args constructor ou builder pour instancier un patient 
			//dans le builder c est pas important de garder l ordre car lorsque il fait build il organise l ordre 
			Patient p=Patient.builder()
						.nom("khadija")
						.malade(true)
						.dateNaissance(new Date())
						.prenom("fsssathi")
						.score(120)
					.build();
			Patient p2=Patient.builder()
					.nom("salma")
					.malade(true)
					.dateNaissance(new Date())
					.prenom("fattthi")
					.score(170)
				.build();
			Patient p3=Patient.builder()
					.nom("otman")
					.malade(true)
					.dateNaissance(new Date())
					.prenom("fathi")
					.score(300)
				.build();
			patientRepository.save(p);
			patientRepository.save(p3);
			patientRepository.save(p2);
	
			
			List<Patient> patients =patientRepository.findAll();
			patients.forEach(patient->{
				System.out.println(patient.toString());
			});
			
		};
	}
	 
	 
	 @Bean
	 CommandLineRunner commandLineRunnerUserDetails(AccountService accountService) {
		 return args->{
			 accountService.addNewRole("ADMIN");
			 accountService.addNewRole("USER");
			 accountService.addNewUser("user1", "1234","user1@gmail.com","1234");
			 accountService.addNewUser("user2", "1234","user2@gmail.com","1234");
			 accountService.addNewUser("user3", "1234","user3@gmail.com","1234");
			 accountService.addNewUser("admin", "1234","admin@gmail.com","1234");
			 accountService.AddRoleToUser("user1", "USER");
			 accountService.AddRoleToUser("user2", "USER");
			 accountService.AddRoleToUser("user3", "USER");
			 accountService.AddRoleToUser("admin", "ADMIN");
			 accountService.AddRoleToUser("admin", "USER");

		 };
	 }
	 
	 
	 
	 
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
}
