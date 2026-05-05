package com.uasz.gestion_utilisateur_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Enseignant extends Utilisateur {

    @Column(nullable=false)
    private String specialite;

    @Column(nullable=false)
    private Integer nombreMaxProjets = 1;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=30)
    private TypeEnseignant typeEnseignant;
}
