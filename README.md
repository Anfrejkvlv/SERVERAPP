# SERVERAPP - Application de Monitoring de Serveurs

Application full-stack développée avec Spring Boot et Angular permettant la gestion et la supervision de serveurs en temps réel.

## Fonctionnalités principales :

Gestion CRUD complète des serveurs (ajout, modification, suppression)
Monitoring en temps réel du statut des serveurs via ping ICMP
Vérification de disponibilité avec timeout de 10 secondes
Stockage des informations serveur (nom, IP, type, mémoire, image)
Interface utilisateur réactive développée en Angular
API REST sécurisée avec Spring Boot
## Technologies utilisées :
- **Backend:** Spring Boot, Spring Data JPA, Lombok
- **Frontend :** Angular
- **Base de données:** MySQL
- **Validation:** Bean Validation 
## Architecture :

Architecture MVC/REST
Entités JPA avec contraintes d'unicité sur les adresses IP
Pattern Repository pour la persistance des données
Gestion des statuts serveur (UP/DOWN)
Projet réalisé dans le cadre d'une formation disponible sur [https://www.getarrays.io/].

## Aperçu
![Interface de gestion](interface.png)