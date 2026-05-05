package com.uasz.gestion_utilisateur_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class CreateEtudiantRequest {
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @Email(message = "Email invalide")
    @NotBlank(message = "L'email est obligatoire")
    @Pattern(regexp = "^[a-z]\\.[a-z0-9]+@zig\\.univ\\.sn$", message = "Email étudiant invalide. Exemple : a.drame123@zig.univ.sn")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    private String motDePasse;

    @NotBlank(message = "Le matricule est obligatoire")
    private String matricule;

    @NotBlank(message = "La filière est obligatoire")
    private String filiere;

    @NotBlank(message = "Le niveau est obligatoire")
    private String niveau;
}
