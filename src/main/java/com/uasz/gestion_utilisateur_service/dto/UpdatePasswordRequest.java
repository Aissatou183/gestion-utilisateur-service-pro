package com.uasz.gestion_utilisateur_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class UpdatePasswordRequest {
    @NotBlank(message = "Le nouveau mot de passe est obligatoire")
    private String nouveauMotDePasse;
}
