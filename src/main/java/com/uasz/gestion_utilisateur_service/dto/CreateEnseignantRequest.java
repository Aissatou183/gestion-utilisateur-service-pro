package com.uasz.gestion_utilisateur_service.dto;

import com.uasz.gestion_utilisateur_service.entity.TypeEnseignant;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class CreateEnseignantRequest {
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @Email(message = "Email invalide")
    @NotBlank(message = "L'email est obligatoire")
    @Pattern(regexp = "^[a-z]\\.[a-z]+@univ-zig\\.sn$", message = "Email enseignant invalide. Exemple : m.gaye@univ-zig.sn")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    private String motDePasse;

    @NotBlank(message = "La spécialité est obligatoire")
    private String specialite;

    @NotNull(message = "Le nombre maximum de projets est obligatoire")
    @Min(value = 1, message = "Le nombre maximum doit être supérieur ou égal à 1")
    private Integer nombreMaxProjets;

    @NotNull(message = "Le type d'enseignant est obligatoire")
    private TypeEnseignant typeEnseignant;
}
