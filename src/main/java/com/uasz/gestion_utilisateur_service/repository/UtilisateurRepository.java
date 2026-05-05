package com.uasz.gestion_utilisateur_service.repository;

import com.uasz.gestion_utilisateur_service.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByEmail(String email);
    boolean existsByEmail(String email);
    List<Utilisateur> findByRole(Role role);
}
