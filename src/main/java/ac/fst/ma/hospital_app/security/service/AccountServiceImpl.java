package ac.fst.ma.hospital_app.security.service;

import java.util.List;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ac.fst.ma.hospital_app.security.entities.AppRole;
import ac.fst.ma.hospital_app.security.entities.AppUser;
import ac.fst.ma.hospital_app.security.repository.AppRoleRepository;
import ac.fst.ma.hospital_app.security.repository.AppUserRepository;

@Service
@Transactional
public class AccountServiceImpl implements AccountService{
	private AppUserRepository appUserRepository;
	private AppRoleRepository appRoleRepository;
	private PasswordEncoder passwordEncoder;
	public AccountServiceImpl(AppUserRepository appUserRepository,AppRoleRepository appRoleRepository,PasswordEncoder passwordEncoder) {
		this.appUserRepository=appUserRepository;   //injection de dependances 
		this.appRoleRepository=appRoleRepository;     // on peut aussi injecter via lombok @AllArgsConstructor
		this.passwordEncoder=passwordEncoder;
	}

	@Override
	public AppUser addNewUser(String username, String password, String email, String confirmedPassord) {
		AppUser appUser=appUserRepository.findByUsername(username);
		if(appUser!=null) throw new RuntimeException("this user already exists ");
		if(!password.equals(confirmedPassord)) throw new RuntimeException("password not match");
		appUser=AppUser.builder()
				.userId(UUID.randomUUID().toString())
				.username(username)
				.password(passwordEncoder.encode(password))
				.email(email)
				.build();
		return appUserRepository.save(appUser);
	}

	@Override
	public AppRole addNewRole(String role) {
		AppRole appRole=appRoleRepository.findById(role).orElse(null);
		if(appRole!=null) throw new RuntimeException("role already exists");
		appRoleRepository.save(AppRole.builder()
				.role(role)
				.build());
		return appRole;
	}

	@Override
	public void AddRoleToUser(String username, String role) {
		AppUser appUser=appUserRepository.findByUsername(username);
		if(appUser==null) throw new RuntimeException("this user does not exist ");
		List<AppRole> roles= appUser.getRoles();
		AppRole appRole=appRoleRepository.findById(role).orElse(null);
		if(appRole==null) throw new RuntimeException("this role does not exist");
		roles.add(appRole);
		//appUserRepository.save(appUser);  pas besoin d'enregistrer car methode transactionnel si on fait modification =>commit 
	}

	@Override
	public void removeRoleFromUser(String username, String role) {
		AppUser appUser=appUserRepository.findByUsername(username);
		if(appUser==null) throw new RuntimeException("this user does not exist ");
		List<AppRole> roles= appUser.getRoles();
		AppRole appRole=appRoleRepository.findById(role).orElse(null);
		if(appRole==null) throw new RuntimeException("this role does not exist");
		roles.remove(appRole);
	
	}

	@Override
	public AppUser loadUserByUsername(String username) {
		return appUserRepository.findByUsername(username);
	}

}
