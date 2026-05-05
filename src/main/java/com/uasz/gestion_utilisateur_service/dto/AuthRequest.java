package com.uasz.gestion_utilisateur_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class AuthRequest {
    @Email(message = "Email invalide")
    @NotBlank(message = "L'email est obligatoire")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    private String motDePasse;
}
