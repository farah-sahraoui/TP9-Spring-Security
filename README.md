# TP Spring Security : Authentification et Gestion des Rôles

Ce projet démontre la mise en œuvre de la sécurité dans une application Spring Boot. L'objectif est de configurer
une authentification en mémoire, de définir des rôles d'utilisateur (ADMIN, USER) et de restreindre l'accès aux ressources
selon ces rôles, le tout avec une page de connexion personnalisée.

## Fonctionnalités Implémentées
Configuration de Sécurité : Utilisation de SecurityFilterChain pour définir les règles d'accès.
Authentification en Mémoire : Gestion des utilisateurs via InMemoryUserDetailsManager (pas de base de données).
### Rôles et Autorisations :
*ADMIN* : Accès total (Admin Dashboard + User Dashboard).
*USER* : Accès limité (User Dashboard uniquement).
Page de Connexion Personnalisée : Utilisation de Thymeleaf pour un formulaire de login propre.
Gestion des Erreurs : Affichage de la page 403 (Forbidden) en cas de tentative d'accès non autorisé.

## Technologies Utilisées
Java 17
Spring Boot 3.x
Spring Security
Thymeleaf (Moteur de templates)
Maven (Gestion des dépendances)

 ## Configuration & Lancement
Le projet est configuré pour tourner sur le port 8083.

Identifiants de test :

Administrateur : admin / 1234
Utilisateur : user / 1111
Pour lancer l'application :

mvn spring-boot:run

## Démonstration et Tests
Voici le déroulement des tests effectués pour valider la sécurité de l'application.

1. Connexion en tant qu'Administrateur
Accès à la page d'accueil, qui redirige automatiquement vers notre formulaire de connexion personnalisé.

Page de Connexion Admin:

![WhatsApp Image 2026-03-28 at 11 31 57](https://github.com/user-attachments/assets/f0e40155-d5f2-4f73-a031-53416776ab32)

Saisie des identifiants administrateur (admin / 1234).

Une fois connecté, l'utilisateur est redirigé vers la page d'accueil sécurisée.

![WhatsApp Image 2026-03-28 at 11 37 32](https://github.com/user-attachments/assets/b64d3d19-72f2-47a7-be38-369d87fa5baf)

L'administrateur a accès à toutes les sections. Voici l'accès au tableau de bord réservé aux admins.

Dashboard Admin:

![WhatsApp Image 2026-03-28 at 11 42 35](https://github.com/user-attachments/assets/9f7807eb-f306-4ea9-a726-fa6caf8a0aa2)
![WhatsApp Image 2026-03-28 at 11 41 24](https://github.com/user-attachments/assets/b8630fad-12c7-44f3-8b1b-60f832f39718)


2. Connexion en tant qu'Utilisateur Standard
Après déconnexion, nous testons l'accès avec un compte standard.

Page de Connexion User:

![WhatsApp Image 2026-03-28 at 11 38 00](https://github.com/user-attachments/assets/443dd9d2-a90e-498c-9c92-2bf516a0b990)

Saisie des identifiants utilisateur (user / 1111).

Une fois connecté, l'utilisateur accède à son espace personnel.
![WhatsApp Image 2026-03-28 at 11 37 32](https://github.com/user-attachments/assets/cd31bad2-975b-4bfa-b447-1fb8eca7e318)

Dashboard User
![WhatsApp Image 2026-03-28 at 11 41 24](https://github.com/user-attachments/assets/547e1e21-a2b1-4ff1-8c01-c65ac650bba4)


3. Test de Restriction d'accès (Sécurité)
Toujours connecté en tant que user (rôle standard), nous tentons d'accéder manuellement à l'URL réservée aux administrateurs : /admin/dashboard.

Spring Security intercepte la requête et bloque l'accès, renvoyant une erreur 403 Forbidden.

![WhatsApp Image 2026-03-28 at 11 41 48](https://github.com/user-attachments/assets/6248f50b-21da-4dd8-a4b7-a2216c121d66)


Erreur 403 Forbidden
Cela prouve que la configuration des rôles fonctionne correctement et protège les ressources sensibles.


## Conclusion
Ce TP a permis de maîtriser les bases de Spring Security : configuration du filtre de chaîne, gestion des utilisateurs en mémoire
et mise en place d'une autorisation basée sur les rôles .
