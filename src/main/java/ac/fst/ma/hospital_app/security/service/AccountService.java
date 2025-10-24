package ac.fst.ma.hospital_app.security.service;

import ac.fst.ma.hospital_app.security.entities.AppRole;
import ac.fst.ma.hospital_app.security.entities.AppUser;

public interface AccountService {
 AppUser addNewUser(String username,String password,String email,String confirmedPassord);
 AppRole addNewRole(String role);
 void AddRoleToUser(String username,String role);
 void removeRoleFromUser(String username,String role);
 AppUser loadUserByUsername(String username) ;
}
