# ProductSec Lab - Chapitre 5 DevSecOps

Projet de synthèse volontairement vulnérable pour apprendre à sécuriser une application Spring Boot + React + PostgreSQL/H2, Docker Compose et GitHub Actions.

## Objectif

Les étudiants partent d'une application de gestion de fiches produits contenant des vulnérabilités de sévérité différente, puis la corrigent progressivement avec les recommandations du cours : validation, contrôle d'accès, secrets, dépendances, conteneurs, CI/CD, SAST/SCA/DAST, scan de secrets et scan de configuration.

## Prérequis

- IntelliJ IDEA Community ou Ultimate
- JDK 21
- Maven 3.9+
- Node.js 22 LTS ou plus récent
- Docker Desktop avec Docker Compose v2
- Git

## Lancement rapide en développement H2

```bash
cd backend
mvn spring-boot:run
```

Puis, dans un second terminal :

```bash
cd frontend
npm install
npm run dev
```

Application React : http://localhost:5173
API REST : http://localhost:8080/api/products
H2 Console : http://localhost:8080/h2-console
Actuator : http://localhost:8080/actuator

## Lancement avec Docker Compose + PostgreSQL qualification

```bash
docker compose -f compose.yml -f compose.qualif.yml up --build
```

Frontend : http://localhost:8088
API : http://localhost:8080
PostgreSQL : localhost:5434

## Avertissement pédagogique

Ce projet contient volontairement des failles : secrets factices en clair, CORS permissif, contrôle d'accès insuffisant, injection SQL, validation absente, endpoint Actuator trop exposé, H2 Console activée, image Docker perfectible, dépendance vulnérable de démonstration. Ne pas déployer tel quel hors environnement de formation local.
