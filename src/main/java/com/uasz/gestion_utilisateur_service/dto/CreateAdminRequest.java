package com.uasz.gestion_utilisateur_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class CreateAdminRequest {
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @Email(message = "Email invalide")
    @NotBlank(message = "L'email est obligatoire")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    private String motDePasse;
}
