package com.uasz.gestion_utilisateur_service.config;

import com.uasz.gestion_utilisateur_service.entity.*;
import com.uasz.gestion_utilisateur_service.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!utilisateurRepository.existsByEmail("admin@uasz.sn")) {
            Admin admin = new Admin();
            admin.setNom("Admin");
            admin.setPrenom("UASZ");
            admin.setEmail("admin@uasz.sn");
            admin.setMotDePasse(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMINISTRATEUR);
            utilisateurRepository.save(admin);
        }
    }
}
