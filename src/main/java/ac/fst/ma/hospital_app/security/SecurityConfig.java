package ac.fst.ma.hospital_app.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import ac.fst.ma.hospital_app.security.service.UserDetailsServiceImpl;

import javax.sql.DataSource;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private UserDetailsServiceImpl userDetailsServiceImpl;
	//@Bean
	public JdbcUserDetailsManager jdbcUserDetailsManager(DataSource dataSource) {
		return new JdbcUserDetailsManager(dataSource);
	}
	
	
	
	
	
	//@Bean
	public InMemoryUserDetailsManager inMemoryUserDetailsManager () {
		String encodedPassword=passwordEncoder.encode("1234");
		return new InMemoryUserDetailsManager(
				User.withUsername("user1").password(encodedPassword).roles("USER").build(),
				User.withUsername("user2").password(encodedPassword).roles("USER").build(),
				User.withUsername("admin").password(encodedPassword).roles("USER","ADMIN").build()
				);
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
	    httpSecurity
	        //.formLogin(Customizer.withDefaults())  
	    	.formLogin().loginPage("/login").defaultSuccessUrl("/").permitAll().and()  
	        .authorizeHttpRequests(ar -> ar
	            .requestMatchers("/admin/**").hasRole("ADMIN")
	            .requestMatchers("/user/**").hasRole("USER")
	            .requestMatchers("/webjars/**","/h2-console/**").permitAll()
	            //.requestMatchers("/deletePatient").hasRole("ADMIN")
	            .anyRequest().authenticated()
	            
	        ).exceptionHandling().accessDeniedPage("/notAuthorized");
	    httpSecurity.rememberMe();
	    httpSecurity.userDetailsService(userDetailsServiceImpl);

	    return httpSecurity.build();
	}

}
