package com.uasz.gestion_utilisateur_service.dto;

import com.uasz.gestion_utilisateur_service.entity.TypeEnseignant;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateEnseignantRequest {

    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    @Email
    @NotBlank
    @Pattern(regexp = "^[a-z]\\.[a-z]+@univ-zig\\.sn$")
    private String email;

    @NotBlank
    private String specialite;

    @NotNull
    @Min(1)
    private Integer nombreMaxProjets;

    @NotNull
    private TypeEnseignant typeEnseignant;
}