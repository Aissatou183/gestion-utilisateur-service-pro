package com.uasz.gestion_utilisateur_service.config;

import com.uasz.gestion_utilisateur_service.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(cors -> cors.configurationSource(request -> {
                    CorsConfiguration config = new CorsConfiguration();

                    config.setAllowedOrigins(List.of(
                            "http://localhost:5173",
                            "http://localhost:5174",
                            "http://localhost:5175",
                            "http://127.0.0.1:5173",
                            "http://127.0.0.1:5174",
                            "http://127.0.0.1:5175"
                    ));

                    config.setAllowedMethods(List.of(
                            "GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"
                    ));

                    config.setAllowedHeaders(List.of("*"));
                    config.setExposedHeaders(List.of("Authorization"));
                    config.setAllowCredentials(true);

                    return config;
                }))
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // Auth
                        .requestMatchers("/api/auth/**").permitAll()

                        // Création utilisateurs : ADMIN seulement
                        .requestMatchers(HttpMethod.POST, "/api/utilisateurs/etudiants")
                        .hasRole("ADMINISTRATEUR")

                        .requestMatchers(HttpMethod.POST, "/api/utilisateurs/enseignants")
                        .hasRole("ADMINISTRATEUR")

                        // Modification utilisateurs : ADMIN seulement
                        .requestMatchers(HttpMethod.PUT, "/api/utilisateurs/etudiants/*")
                        .hasRole("ADMINISTRATEUR")

                        .requestMatchers(HttpMethod.PUT, "/api/utilisateurs/enseignants/*")
                        .hasRole("ADMINISTRATEUR")

                        .requestMatchers(HttpMethod.PATCH, "/api/utilisateurs/*/mot-de-passe")
                        .hasRole("ADMINISTRATEUR")

                        .requestMatchers(HttpMethod.DELETE, "/api/utilisateurs/*")
                        .hasRole("ADMINISTRATEUR")

                        // Consultation
                        .requestMatchers(HttpMethod.GET, "/api/utilisateurs")
                        .hasRole("ADMINISTRATEUR")

                        .requestMatchers(HttpMethod.GET, "/api/utilisateurs/enseignants")
                        .hasAnyRole("ADMINISTRATEUR", "ENSEIGNANT", "ETUDIANT")

                        .requestMatchers(HttpMethod.GET, "/api/utilisateurs/etudiants")
                        .hasAnyRole("ADMINISTRATEUR", "ENSEIGNANT")

                        .requestMatchers(HttpMethod.GET, "/api/utilisateurs/*")
                        .hasAnyRole("ADMINISTRATEUR", "ENSEIGNANT", "ETUDIANT")

                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}