package com.uasz.gestion_utilisateur_service.service;

import com.uasz.gestion_utilisateur_service.dto.*;
import com.uasz.gestion_utilisateur_service.entity.*;
import com.uasz.gestion_utilisateur_service.exception.BadRequestException;
import com.uasz.gestion_utilisateur_service.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurResponse creerAdmin(CreateAdminRequest request) {
        verifierEmail(request.getEmail());

        Admin admin = new Admin();
        admin.setNom(request.getNom());
        admin.setPrenom(request.getPrenom());
        admin.setEmail(request.getEmail().trim().toLowerCase());
        admin.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
        admin.setRole(Role.ADMINISTRATEUR);

        return toResponse(utilisateurRepository.save(admin));
    }

    public UtilisateurResponse creerEtudiant(CreateEtudiantRequest request) {
        verifierEmail(request.getEmail());

        Etudiant etudiant = new Etudiant();
        etudiant.setNom(request.getNom());
        etudiant.setPrenom(request.getPrenom());
        etudiant.setEmail(request.getEmail().trim().toLowerCase());
        etudiant.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
        etudiant.setRole(Role.ETUDIANT);
        etudiant.setMatricule(request.getMatricule());
        etudiant.setFiliere(request.getFiliere());
        etudiant.setNiveau(request.getNiveau());

        return toResponse(utilisateurRepository.save(etudiant));
    }

    public UtilisateurResponse creerEnseignant(CreateEnseignantRequest request) {
        verifierEmail(request.getEmail());

        Enseignant enseignant = new Enseignant();
        enseignant.setNom(request.getNom());
        enseignant.setPrenom(request.getPrenom());
        enseignant.setEmail(request.getEmail().trim().toLowerCase());
        enseignant.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
        enseignant.setRole(Role.ENSEIGNANT);
        enseignant.setSpecialite(request.getSpecialite());
        enseignant.setNombreMaxProjets(request.getNombreMaxProjets());
        enseignant.setTypeEnseignant(request.getTypeEnseignant());

        return toResponse(utilisateurRepository.save(enseignant));
    }

    public List<UtilisateurResponse> listerTous() {
        return utilisateurRepository.findAll().stream().map(this::toResponse).toList();
    }

    public List<UtilisateurResponse> listerEnseignants() {
        return utilisateurRepository.findByRole(Role.ENSEIGNANT).stream().map(this::toResponse).toList();
    }

    public List<UtilisateurResponse> listerEtudiants() {
        return utilisateurRepository.findByRole(Role.ETUDIANT).stream().map(this::toResponse).toList();
    }

    public UtilisateurResponse trouverParId(Long id) {
        return utilisateurRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new BadRequestException("Utilisateur introuvable"));
    }

    public void modifierMotDePasse(Long id, UpdatePasswordRequest request) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Utilisateur introuvable"));

        utilisateur.setMotDePasse(passwordEncoder.encode(request.getNouveauMotDePasse()));
        utilisateurRepository.save(utilisateur);
    }

    public void supprimer(Long id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Utilisateur introuvable"));

        if (utilisateur.getEmail().equalsIgnoreCase("admin@uasz.sn")) {
            throw new BadRequestException("Impossible de supprimer l'administrateur principal");
        }

        utilisateurRepository.delete(utilisateur);
    }

    private void verifierEmail(String email) {
        if (utilisateurRepository.existsByEmail(email.trim().toLowerCase())) {
            throw new BadRequestException("Cet email existe déjà");
        }
    }

    private UtilisateurResponse toResponse(Utilisateur utilisateur) {
        UtilisateurResponse response = UtilisateurResponse.builder()
                .id(utilisateur.getId())
                .nom(utilisateur.getNom())
                .prenom(utilisateur.getPrenom())
                .email(utilisateur.getEmail())
                .role(utilisateur.getRole())
                .build();

        if (utilisateur instanceof Etudiant etudiant) {
            response.setMatricule(etudiant.getMatricule());
            response.setFiliere(etudiant.getFiliere());
            response.setNiveau(etudiant.getNiveau());
        }

        if (utilisateur instanceof Enseignant enseignant) {
            response.setSpecialite(enseignant.getSpecialite());
            response.setNombreMaxProjets(enseignant.getNombreMaxProjets());
            response.setTypeEnseignant(enseignant.getTypeEnseignant());
        }

        return response;
    }
    public UtilisateurResponse modifierEtudiant(Long id, UpdateEtudiantRequest request) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Utilisateur introuvable"));

        if (!(utilisateur instanceof Etudiant etudiant)) {
            throw new BadRequestException("Cet utilisateur n'est pas un étudiant");
        }

        utilisateurRepository.findByEmail(request.getEmail().trim().toLowerCase())
                .ifPresent(u -> {
                    if (!u.getId().equals(id)) {
                        throw new BadRequestException("Cet email existe déjà");
                    }
                });

        etudiant.setNom(request.getNom());
        etudiant.setPrenom(request.getPrenom());
        etudiant.setEmail(request.getEmail().trim().toLowerCase());
        etudiant.setMatricule(request.getMatricule());
        etudiant.setFiliere(request.getFiliere());
        etudiant.setNiveau(request.getNiveau());

        return toResponse(utilisateurRepository.save(etudiant));
    }

    public UtilisateurResponse modifierEnseignant(Long id, UpdateEnseignantRequest request) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Utilisateur introuvable"));

        if (!(utilisateur instanceof Enseignant enseignant)) {
            throw new BadRequestException("Cet utilisateur n'est pas un enseignant");
        }

        utilisateurRepository.findByEmail(request.getEmail().trim().toLowerCase())
                .ifPresent(u -> {
                    if (!u.getId().equals(id)) {
                        throw new BadRequestException("Cet email existe déjà");
                    }
                });

        enseignant.setNom(request.getNom());
        enseignant.setPrenom(request.getPrenom());
        enseignant.setEmail(request.getEmail().trim().toLowerCase());
        enseignant.setSpecialite(request.getSpecialite());
        enseignant.setNombreMaxProjets(request.getNombreMaxProjets());
        enseignant.setTypeEnseignant(request.getTypeEnseignant());

        return toResponse(utilisateurRepository.save(enseignant));
    }
}
