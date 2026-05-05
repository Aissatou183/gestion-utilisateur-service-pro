package com.uasz.gestion_utilisateur_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Etudiant extends Utilisateur {

    @Column(unique=true, nullable=false)
    private String matricule;

    @Column(nullable=false)
    private String filiere;

    @Column(nullable=false)
    private String niveau;
}
