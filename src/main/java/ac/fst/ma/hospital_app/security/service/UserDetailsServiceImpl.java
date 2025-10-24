package ac.fst.ma.hospital_app.security.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import ac.fst.ma.hospital_app.security.entities.AppUser;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor         //pour l'injection 
public class UserDetailsServiceImpl implements UserDetailsService{
	private AccountService accountService;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		AppUser appUser=accountService.loadUserByUsername(username);
		if(appUser==null) throw new RuntimeException("this user does not exist");
		String[] roles=appUser.getRoles().stream().map(u->u.getRole()).toArray(String[]::new);
		UserDetails userDetails=User
				.withUsername(appUser.getUsername())
				.password(appUser.getPassword())
				.roles(roles).build();
		return userDetails;
	}

}
