package com.uasz.gestion_utilisateur_service.dto;

import com.uasz.gestion_utilisateur_service.entity.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {
    private String token;
    private String type;
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private Role role;
}
