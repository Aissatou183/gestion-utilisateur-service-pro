package com.uasz.gestion_utilisateur_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String nom;

    @Column(nullable=false)
    private String prenom;

    @Column(unique=true, nullable=false)
    private String email;

    @Column(nullable=false)
    private String motDePasse;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=30)
    private Role role;
}
