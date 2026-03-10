# Système de Réservation de Bus au Togo — Microservices

**Cours : Programmation Répartie — Semestre 4**  
**Technologies : Spring Boot 4.0.3 — PostgreSQL — REST API — JPA**

---

## Architecture

| Microservice | Port | Base de données | Rôle |
|---|---|---|---|
| auth-service | 8081 | auth_db | Gestion des utilisateurs |
| reservation-service | 8082 | reservation_db | Gestion des trajets et réservations |
| paiement-service | 8083 | paiement_db | Gestion des paiements |
| notification-service | 8084 | notification_db | Envoi des notifications |

---

## Prérequis

- Java 17
- Maven
- PostgreSQL 16+
- Postman (pour les tests)

---

## Installation

### 1. Créer les bases de données dans PostgreSQL

Dans pgAdmin, créer les 4 bases de données suivantes :

```
auth_db
reservation_db
paiement_db
notification_db
```

### 2. Configurer le mot de passe PostgreSQL

Dans chaque fichier `src/main/resources/application.yml`, vérifier que le mot de passe correspond à votre configuration PostgreSQL :

```yaml
spring:
  datasource:
    username: postgres
    password: postgres  # changer si nécessaire
```

---

## Lancer les services

Ouvrir **4 terminaux séparés** et lancer chaque service :

**Terminal 1 — auth-service**
```bash
cd auth-service
mvn spring-boot:run -DskipTests
```

**Terminal 2 — reservation-service**
```bash
cd reservation-service
mvn spring-boot:run -DskipTests
```

**Terminal 3 — paiement-service**
```bash
cd paiement-service
mvn spring-boot:run -DskipTests
```

**Terminal 4 — notification-service**
```bash
cd notification-service
mvn spring-boot:run -DskipTests
```

> Les tables se créent automatiquement au démarrage grâce à `ddl-auto: update`.

---

## Tests avec Postman

### Étape 1 — Créer un utilisateur
```
POST http://localhost:8081/api/utilisateurs
```
```json
{
    "nomComplet": "Kossi Mensah",
    "email": "kossi@gmail.com",
    "telephone": "90112233"
}
```
> Copier l'`id` retourné.

---

### Étape 2 — Créer un trajet
```
POST http://localhost:8082/api/trajets
```
```json
{
    "villeDepart": "Lome",
    "villeArrivee": "Kara",
    "dateDepart": "2026-03-20 07:00",
    "nombreSiegesTotal": 40,
    "prixFcfa": 6000
}
```
> Copier l'`id` retourné.

---

### Étape 3 — Créer une réservation
```
POST http://localhost:8082/api/reservations
```
```json
{
    "utilisateurId": "UUID_UTILISATEUR",
    "trajetId": "UUID_TRAJET",
    "numeroSiege": 12
}
```
> Copier l'`id` retourné.

---

### Étape 4 — Effectuer un paiement
```
POST http://localhost:8083/api/paiements
```
```json
{
    "reservationId": "UUID_RESERVATION",
    "utilisateurId": "UUID_UTILISATEUR",
    "montantFcfa": 6000
}
```

---

### Étape 5 — Envoyer une notification
```
POST http://localhost:8084/api/notifications
```
```json
{
    "utilisateurId": "UUID_UTILISATEUR",
    "message": "Votre réservation Lomé - Kara du 2026-03-20 est confirmée. Siège 12."
}
```

---

## Structure du projet

```
systeme-reservation-bus/
├── auth-service/
├── reservation-service/
├── paiement-service/
└── notification-service/
```

---

## Notes

- La sécurité JWT sera ajoutée à la prochaine séance.
- Les microservices communiquent directement entre eux via REST API.
- Chaque microservice possède sa propre base de données PostgreSQL.
