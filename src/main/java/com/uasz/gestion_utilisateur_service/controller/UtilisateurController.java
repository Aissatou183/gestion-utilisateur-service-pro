package com.uasz.gestion_utilisateur_service.controller;

import com.uasz.gestion_utilisateur_service.dto.*;
import com.uasz.gestion_utilisateur_service.service.UtilisateurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    @PostMapping("/admins")
    public UtilisateurResponse creerAdmin(@Valid @RequestBody CreateAdminRequest request) {
        return utilisateurService.creerAdmin(request);
    }

    @PostMapping("/etudiants")
    public UtilisateurResponse creerEtudiant(@Valid @RequestBody CreateEtudiantRequest request) {
        return utilisateurService.creerEtudiant(request);
    }

    @PostMapping("/enseignants")
    public UtilisateurResponse creerEnseignant(@Valid @RequestBody CreateEnseignantRequest request) {
        return utilisateurService.creerEnseignant(request);
    }

    @GetMapping
    public List<UtilisateurResponse> listerTous() {
        return utilisateurService.listerTous();
    }

    @GetMapping("/enseignants")
    public List<UtilisateurResponse> listerEnseignants() {
        return utilisateurService.listerEnseignants();
    }

    @GetMapping("/etudiants")
    public List<UtilisateurResponse> listerEtudiants() {
        return utilisateurService.listerEtudiants();
    }

    @GetMapping("/{id}")
    public UtilisateurResponse trouverParId(@PathVariable Long id) {
        return utilisateurService.trouverParId(id);
    }

    @PatchMapping("/{id}/mot-de-passe")
    public Map<String, String> modifierMotDePasse(@PathVariable Long id,
                                                   @Valid @RequestBody UpdatePasswordRequest request) {
        utilisateurService.modifierMotDePasse(id, request);
        return Map.of("message", "Mot de passe modifié avec succès");
    }

    @DeleteMapping("/{id}")
    public Map<String, String> supprimer(@PathVariable Long id) {
        utilisateurService.supprimer(id);
        return Map.of("message", "Utilisateur supprimé avec succès");
    }
    @PutMapping("/etudiants/{id}")
    public UtilisateurResponse modifierEtudiant(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEtudiantRequest request
    ) {
        return utilisateurService.modifierEtudiant(id, request);
    }

    @PutMapping("/enseignants/{id}")
    public UtilisateurResponse modifierEnseignant(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEnseignantRequest request
    ) {
        return utilisateurService.modifierEnseignant(id, request);
    }

}
