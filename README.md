# Location de voitures

Application web de location de voitures en **architecture 4 tiers**, réalisée en projet académique à l'ISET Charguia.

## Architecture

![Architecture 4 tiers](docs/architecture.png)

| Tier | Technologie | Dossier |
|---|---|---|
| Présentation | Angular | `location-voiture/` |
| Logique métier et API REST | Spring Boot (Java) | `locationvoiture/locationvoiture/` |
| Accès aux données | Spring Data JPA (repositories) | `locationvoiture/locationvoiture/` |
| Données | PostgreSQL | - |

Le back-end est organisé en couches : **controllers**, **services** (avec leurs interfaces), **repositories** et **entities**.

## Fonctionnalités

- **Inscription et connexion**, avec deux rôles : client et administrateur (routes protégées par des guards Angular)
- **Parc de voitures** consultable par le client et **réservation** en ligne
- **Historique** des réservations et **profil** du client
- **Espace administrateur** : gestion des voitures, des clients et des réservations, **tableau de bord**

## Lancer le projet

**Back-end** (port 8081) : créer une base PostgreSQL `location`, renseigner le mot de passe dans `application.properties`, puis :
```bash
cd locationvoiture/locationvoiture
./mvnw spring-boot:run
```

**Front-end** :
```bash
cd location-voiture
npm install
ng serve
```

## Auteure

**Hiba MEGUEBLI**, étudiante en développement full-stack à l'ISET Charguia · [LinkedIn](https://www.linkedin.com/in/hiba-meguebli-dev)
