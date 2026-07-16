package conference.auth;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import conference.domain.AppUser;
import conference.repositories.AppUserRepository;

@Service
public class AuthUtility implements UserDetailsService {
    private final AppUserRepository appUserRepository;
    AuthUtility(AppUserRepository appUserRepository){this.appUserRepository = appUserRepository;}

    @Override
    public UserDetails loadUserByUsername(String username){
        AppUser user = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return User.withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name()).build();
    }
}
