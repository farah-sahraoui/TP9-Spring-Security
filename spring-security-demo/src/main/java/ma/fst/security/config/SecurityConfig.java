package ma.fst.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    /**
     * Définition d'un service d'utilisateurs en mémoire.
     * Ici, nous créons deux profils distincts pour tester les autorisations.
     */
    @Bean
    public UserDetailsService definirUtilisateurs() {

        UserDetails compteAdmin = User.builder()
                .username("admin")
                .password("{noop}1234")
                .roles("ADMIN")
                .build();

        UserDetails compteUser = User.builder()
                .username("user")
                .password("{noop}1111")
                .roles("USER")
                .build();


        return new InMemoryUserDetailsManager(compteAdmin, compteUser);
    }

    /**
     * Configuration du filtre de sécurité HTTP.
     * Définit qui a le droit d'accéder à quoi.
     */
    @Bean
    public SecurityFilterChain configurerRequetes(HttpSecurity http) throws Exception {
        http

                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")
                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }
}