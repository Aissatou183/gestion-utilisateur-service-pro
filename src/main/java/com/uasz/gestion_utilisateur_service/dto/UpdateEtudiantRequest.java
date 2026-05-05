package com.uasz.gestion_utilisateur_service.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateEtudiantRequest {

    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    @Email
    @NotBlank
    @Pattern(regexp = "^[a-z]\\.[a-z0-9]+@zig\\.univ\\.sn$")
    private String email;

    @NotBlank
    private String matricule;

    @NotBlank
    private String filiere;

    @NotBlank
    private String niveau;
}