# GymConnect – Aperçu de l'application

## Vision rapide
- Plateforme full-stack (Android + Spring Boot) pour gérer salle de sport, abonnements, présences et cours.
- Authentification JWT : connexion/inscription clients; rôles (ADMIN/CLIENT) pour sécuriser les APIs.
- Côté client Android : profils, abonnements, cours, salles, coaches, présences, heures de travail des coaches.
- Côté serveur : services REST, persistance JPA/Hibernate, validation, sécurité Spring Security.

## Périmètre fonctionnel
- **Auth** : login, register, profil courant (`/api/auth/login`, `/api/auth/register`, `/api/auth/profile`).
- **Abonnements** : types d'abonnement (CRUD admin), abonnements client (création par admin), statut ACTIF/EXPIRE/ANNULE, dates début/fin.
- **Cours** : CRUD sécurisé, association coach/salle, consultation.
- **Coaches & Salles** : listing protégé par auth, utilisés pour cours et présences.
- **Présences** : enregistrement/consultation par date ou coach.
- **Heures de travail** : définition et récupération des heures pour chaque coach.
- **Profil client (app)** : affiche données personnelles + abonnement actif (type, date de fin, jours restants si date future).

## Architecture & modules
- **front/** : application Android (Java) utilisant Retrofit pour les appels REST, stockage du token en `SharedPreferences`, écrans principaux :
  - `LoginActivity`, `ClientProfileActivity`, `AjouterCoursActivity`, `GererPresenceCoachActivity`, `AjouterHeureTravailActivity`, gestion types d’abonnement (`AjouterAbonnementActivity`, `AbonnementAdapter`).
  - `GymApiService` centralise les endpoints; `RetrofitClient` configure la base URL.
- **backend/** : Spring Boot
  - Domaines : `Client`, `Abonnement`, `TypeAbonnement`, `Coach`, `Salle`, `Reservation` (présent), `Cours` (si existant), enums `Role`, `StatutAbonnement`.
  - Repositories JPA : `ClientRepository`, `AbonnementRepository`, `TypeAbonnementRepository`, etc.
  - Controllers : `ClientController` (auth/profil), `AbonnementController` (abonnements), autres contrôleurs pour cours/coaches/salles/présences/heures.
  - Sécurité : Spring Security + JWT (filtres dans config, rôles pour restreindre certaines routes aux admins).

## Données & règles clés
- **Abonnement actif** : `statut = ACTIF` et `dateFin >= aujourd'hui`. Le profil retourne `abonnementActif`, `typeAbonnementNom`, `abonnementDateFin`.
- **Types d’abonnement** : `nomType`, `prix`, `remise` optionnelle, `duree` (texte, ex: "30 jours").
- **Relations** : `Client` 1..* `Abonnement`, `TypeAbonnement` 1..* `Abonnement`, `Cours` lié à `Coach` et `Salle`.
- **Validation** : dates d’abonnement doivent être présentes et >= aujourd’hui; unique `nomType` pour les types.

## Endpoints principaux (non exhaustif)
- Auth: `POST /api/auth/login`, `POST /api/auth/register`, `GET /api/auth/profile` (token requis).
- Types abonnement: `GET/POST/PUT/DELETE /api/types-abonnement` (auth, PUT/POST/DELETE souvent admin).
- Abonnements client: `POST /api/clients/{clientId}/abonnements` (admin), `GET /api/abonnements/all` (admin).
- Cours: `GET /api/cours`, `POST /api/cours`, `PUT /api/cours/{id}`, `DELETE /api/cours/{id}` (auth); `GET /api/cours/{id}` public/mixtes selon config.
- Coaches/Salles: `GET /api/coaches`, `GET /api/salles` (auth).
- Présences: `POST /api/presences`, `GET /api/presences/date/{date}`, `GET /api/presences/coach/{coachId}` (auth).
- Heures de travail: `POST /api/heures-travail/coach/{coachId}`, `GET /api/heures-travail/coach/{coachId}` (auth).

## Flux typique utilisateur (client)
1) S'inscrire ou se connecter → reçoit un JWT stocké en local.
2) Accéder au profil → l’app appelle `/api/auth/profile` et affiche infos + abonnement actif si présent.
3) Consulter cours, salles, coaches → appels sécurisés avec le header `Authorization: Bearer <token>`.
4) Présence / interactions coach → selon fonctionnalités activées.

## Conventions côté Android
- Token lu dans `SharedPreferences ("GymAppPrefs", "auth_token")` et passé à chaque appel sécurisé via `Authorization` header.
- Affichage profil : carte "Abonnement actif" visible seulement si `abonnementActif == true`.
- Toasts courts pour erreurs réseau ou session expirée.

## Build & exécution
- Backend : `mvn clean compile` puis `mvn spring-boot:run` (port 7070 par défaut). Assurer le port libre avant démarrage.
- Front : `./gradlew assembleDebug` ou depuis Android Studio; la base URL pointe sur `http://10.0.2.2:7070/` pour l’émulateur.
- Données de test : script `INSERT_DONNEES_TEST.sql` (coaches, salles, types d’abonnement, etc.).

## Points de vigilance
- Libérer le port 7070 avant de lancer le backend.
- S'assurer que les abonnements créés ont `statut = ACTIF` et une `dateFin` future pour apparaître dans le profil.
- Tous les endpoints protégés exigent le header `Authorization`.
- JSON récursifs évités via `@JsonIgnore`/`@JsonIgnoreProperties` sur les relations (Coach/Salle/Abonnement).

## Pour aller plus loin
- Ajouter historique des abonnements dans le profil (côté API + UI).
- Mettre en place rafraîchissement de token ou logout automatique sur 401/403.
- Internationalisation des libellés côté Android (actuellement en français).
