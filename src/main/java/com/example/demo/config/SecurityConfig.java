


package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.example.demo.service.CuatomUserDetailsService;

@Configuration
public class SecurityConfig {

    private final CuatomUserDetailsService userDetailsService;

    public SecurityConfig(CuatomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    // Bean pour encoder les mots de passe
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Bean pour l'authentification avec UserDetailsService
    @Bean
    public DaoAuthenticationProvider authProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    // Configuration des endpoints et sécurité
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.authenticationProvider(authProvider())
            .authorizeHttpRequests(auth -> auth
//                // Pages publiques
//                .requestMatchers("/login").permitAll()
//                // Endpoints accessibles uniquement par ADMIN
//                .requestMatchers("/admin/**").hasRole("ADMIN")
//                // Endpoints accessibles par ADMIN ou PHARMACIEN
//                .requestMatchers("/produits/**").hasAnyRole("ADMIN", "PHARMACIEN","CLIENT")
//                // Endpoints ventes accessibles par PHARMACIEN ou CAISSIER
//                .requestMatchers("/vente/**").hasAnyRole("PHARMACIEN", "CAISSIER")
//                // Consultation publique (CLIENT)
//                .requestMatchers("/produits/consultation/**").hasAnyRole("CLIENT","ADMIN", "PHARMACIEN")
//                .requestMatchers("/vente/liste").hasAnyRole("PHARMACIEN", "CAISSIER") // PHARMACIEN et CAISSIER peuvent voir la liste
//                .requestMatchers("/vente/nouvelle").hasRole("PHARMACIEN") // Seul PHARMACIEN peut créer une vente
//                // Tout le reste nécessite authentification
            		
            		.requestMatchers("/login").permitAll()

                    // Endpoints accessibles uniquement par ADMIN
                    .requestMatchers("/admin/**").hasRole("ADMIN")

                    // Endpoints accessibles par ADMIN ou PHARMACIEN
                    .requestMatchers("/produits/**").hasAnyRole("ADMIN", "PHARMACIEN")

                    // Consultation publique (si tu as un client réel)
                    .requestMatchers("/produits/consultation/**").hasAnyRole("CLIENT", "ADMIN", "PHARMACIEN")

                    // Ventes
                    .requestMatchers("/vente/liste").hasAnyRole("PHARMACIEN", "CAISSIER") // CAISSIER et PHARMACIEN peuvent voir la liste
                    .requestMatchers("/vente/nouvelle").hasRole("PHARMACIEN") // Seul PHARMACIEN peut créer une vente
                .anyRequest().authenticated())
            // Login avec formulaire
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/index", true)
                .permitAll())
            // Logout accessible à tous
            .logout(logout -> logout.permitAll())
            // Désactivation CSRF pour Postman (à activer en prod)
            .exceptionHandling(ex -> ex.accessDeniedPage("/access-denied"))
            .csrf(csrf -> csrf.disable());

        return http.build();
    }
}
