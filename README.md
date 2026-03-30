# Rapport de TP : Déploiement Spring Boot avec Docker

## Introduction
Ce projet constitue la solution technique pour le TP portant sur la conteneurisation d'une application Java Spring Boot. L'objectif principal était de transformer une application monolithique en un service portable capable de s'exécuter dans un environnement isolé, tout en communiquant avec une base de données MySQL également conteneurisée.

## Structure du Projet
- **GroupId** : `ma.ens`
- **ArtifactId** : `springdocker`
- **Technologies** : Spring Boot 3, Java 17, Docker, Docker Compose, MySQL.

## Analyse des Résultats

### 1. Construction de l'Image (Dockerfile)
Le fichier `Dockerfile` utilise une image de base `eclipse-temurin:17-jdk-jammy` pour garantir un environnement d'exécution Java 17 léger et sécurisé. 
- L'image générée encapsule le fichier JAR produit par Maven.
- Le port 8080 est exposé pour permettre l'accès externe à l'API.

### 2. Orchestration avec Docker Compose
L'utilisation de `docker-compose.yml` a permis de définir une infrastructure multi-conteneurs :
- **Service Base de Données** : Un conteneur MySQL 8.0 avec persistance des données via un volume nommé `db-persistence`.
- **Service Applicatif** : L'application Spring Boot configurée pour se connecter au service de base de données en utilisant le nom d'hôte interne du réseau Docker (`database-service`).

### 3. Validation de la Communication
Lors de l'exécution via `docker-compose up`, nous avons observé les points suivants :
- L'application attend la disponibilité du port MySQL grâce à la directive `depends_on`.
- Les variables d'environnement injectées dans le conteneur Spring Boot surchargent les propriétés locales (`application.properties`), permettant une flexibilité totale entre les environnements de développement et de production.
- L'accès à `http://localhost:8080/api/status` confirme que le serveur est opérationnel.

## Conclusion
Ce TP a démontré l'efficacité de Docker pour résoudre les problèmes de dépendances et de configuration environnementale. La séparation des services (Base de données et Application) via Docker Compose facilite la maintenance et le passage vers des architectures de microservices ou des déploiements Cloud (Kubernetes).

Les compétences acquises incluent la rédaction de manifestes Docker, la gestion des réseaux virtuels entre conteneurs et la mise en place de volumes pour la persistance des données critiques.
