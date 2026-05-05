# Gestion Utilisateur Service - UASZ

Microservice Spring Boot pour la gestion des utilisateurs du système de gestion des projets académiques.

## Port
```txt
8081
```

## Base de données
```txt
gestion_utilisateur_db
```

## Compte admin initial
```txt
Email : admin@uasz.sn
Mot de passe : admin123
```

## Lancement
```bash
mvn clean install
mvn spring-boot:run
```

## Connexion
```http
POST http://localhost:8081/api/auth/login
```

```json
{
  "email": "admin@uasz.sn",
  "motDePasse": "admin123"
}
```

## Créer enseignant
```http
POST http://localhost:8081/api/utilisateurs/enseignants
Authorization: Bearer TOKEN_ADMIN
```

```json
{
  "nom": "Gaye",
  "prenom": "Mouhamadou",
  "email": "m.gaye@univ-zig.sn",
  "motDePasse": "passer123",
  "specialite": "Génie Logiciel",
  "nombreMaxProjets": 5,
  "typeEnseignant": "PERMANENT"
}
```

## Créer étudiant
```http
POST http://localhost:8081/api/utilisateurs/etudiants
Authorization: Bearer TOKEN_ADMIN
```

```json
{
  "nom": "Drame",
  "prenom": "Aissatou",
  "email": "a.drame123@zig.univ.sn",
  "motDePasse": "passer123",
  "matricule": "M2026001",
  "filiere": "Génie Logiciel",
  "niveau": "Master 1"
}
```
