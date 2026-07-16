package conference.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class MainAuth {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        return http.authorizeHttpRequests(auth ->
                auth.requestMatchers("/", "/conferences/**", "/talks/**", "/participant/registration", "/speaker/registration", "/css/**", "/error")
                        .permitAll()
                        .requestMatchers("/participant/view-talk-registrations", "/participant/register-talk", "/participant/cancel-registration").hasRole("PARTICIPANT")
                        .requestMatchers("/speaker/view-talks", "/speaker/change-bio", "/speaker/profile").hasRole("SPEAKER")
                        .requestMatchers("/create/**", "/edit/**").hasAnyRole("EVENT_MANAGER", "ADMIN")
                        .requestMatchers("/users", "/change-role/{id}").hasRole("ADMIN"))
                .formLogin(
                        form ->
                                form.loginPage("/login").permitAll()
                )
                .logout(conf -> conf.logoutUrl("/logout").permitAll())
                .build();

    }
    @Bean
    PasswordEncoder encoder(){return new BCryptPasswordEncoder();}
}
