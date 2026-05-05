package com.uasz.gestion_utilisateur_service.dto;

import com.uasz.gestion_utilisateur_service.entity.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UtilisateurResponse {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private Role role;

    private String matricule;
    private String filiere;
    private String niveau;

    private String specialite;
    private Integer nombreMaxProjets;
    private TypeEnseignant typeEnseignant;
}
