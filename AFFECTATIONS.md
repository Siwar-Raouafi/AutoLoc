# Module Affectations et Désaffectations

Ce document résume les ajouts et modifications effectués pour appliquer les **affectations et désaffectations** sur toutes les relations du projet dans un module dédié.

---

## 1. Fichiers créés

| Fichier | Rôle |
| :--- | :--- |
| `src/main/java/tn/esprit/autoloc/service/affectation/IAffectationService.java` | Interface regroupant les 8 affectations et 8 désaffectations du projet. |
| `src/main/java/tn/esprit/autoloc/service/affectation/AffectationServiceImpl.java` | Implémentation transactionnelle (`@Transactional`) avec maintien de la cohérence bidirectionnelle des relations JPA. |
| `src/main/java/tn/esprit/autoloc/controller/AffectationRestController.java` | Contrôleur REST dédié sous `/api/affectations` (tag Swagger : `Gestion Affectations et Désaffectations`). |

---

## 2. Endpoints exposés (`/autoloc/api/affectations`)

| Relation | Type | Affectation | Désaffectation |
| :--- | :--- | :--- | :--- |
| **Employé ↔ Agence** | `@ManyToOne` | `PUT /employes/{idEmploye}/agences/{idAgence}` | `PUT /employes/{idEmploye}/desaffecter` |
| **Véhicule ↔ Agence** | `@ManyToOne` | `PUT /vehicules/{idVehicule}/agences/{idAgence}` | `PUT /vehicules/{idVehicule}/desaffecter` |
| **Véhicule ↔ Équipement** | `@ManyToMany` | `PUT /vehicules/{idVehicule}/equipements/{idEquipement}` | `DELETE /vehicules/{idVehicule}/equipements/{idEquipement}` |
| **Maintenance ↔ Véhicule** | `@ManyToOne` | `PUT /maintenances/{idMaintenance}/vehicules/{idVehicule}` | `PUT /maintenances/{idMaintenance}/desaffecter` |
| **Réservation ↔ Client** | `@ManyToOne` | `PUT /reservations/{idReservation}/clients/{idClient}` | `PUT /reservations/{idReservation}/client/desaffecter` |
| **Réservation ↔ Véhicule** | `@ManyToOne` | `PUT /reservations/{idReservation}/vehicules/{idVehicule}` | `PUT /reservations/{idReservation}/vehicule/desaffecter` |
| **Contrat ↔ Réservation** | `@OneToOne` | `PUT /contrats/{idContrat}/reservations/{idReservation}` | `PUT /contrats/{idContrat}/desaffecter` |
| **Paiement ↔ Contrat** | `@ManyToOne` | `PUT /paiements/{idPaiement}/contrats/{idContrat}` | `PUT /paiements/{idPaiement}/desaffecter` |

---

## 3. Fichiers modifiés

- **Nettoyage des méthodes partielles** (déplacées dans le module dédié) :
  - `src/main/java/tn/esprit/autoloc/service/IEmployeService.java`
  - `src/main/java/tn/esprit/autoloc/service/EmployeServiceImpl.java`
  - `src/main/java/tn/esprit/autoloc/controller/EmployeRestController.java`
  - `src/main/java/tn/esprit/autoloc/service/IVehiculeService.java`
- **Clés étrangères rendues nullables (`@JoinColumn`) et sérialisation JSON (`@JsonIgnore` / `@JsonIgnoreProperties`)** :
  - `src/main/java/tn/esprit/autoloc/domain/Employe.java`
  - `src/main/java/tn/esprit/autoloc/domain/Client.java`
  - `src/main/java/tn/esprit/autoloc/domain/Maintenance.java`
  - `src/main/java/tn/esprit/autoloc/domain/Reservation.java`
  - `src/main/java/tn/esprit/autoloc/domain/Contrat.java`
  - `src/main/java/tn/esprit/autoloc/domain/Paiement.java`

---

## 4. Passage aux DTOs avec MapStruct (sur tout le projet)

Toutes les réponses des contrôleurs REST (les 9 contrôleurs CRUD + `AffectationRestController`) retournent désormais des **DTOs** à la place des entités JPA.

### Configuration (`pom.xml`)
- Ajout de `org.mapstruct:mapstruct` (`1.5.5.Final`) et `org.mapstruct:mapstruct-processor` (`1.5.5.Final`).
- Ajout de `org.projectlombok:lombok-mapstruct-binding` (`0.2.0`) dans `maven-compiler-plugin`.

### DTOs créés (`src/main/java/tn/esprit/autoloc/dto/`)
- `AgenceDTO.java`
- `ClientDTO.java` *(champ sensible `numPermis` masqué)*
- `ContratDTO.java`
- `EmployeDTO.java`
- `EquipementDTO.java`
- `MaintenanceDTO.java`
- `PaiementDTO.java`
- `ReservationDTO.java`
- `VehiculeDTO.java`

### Mappers MapStruct créés (`src/main/java/tn/esprit/autoloc/mapper/`)
- `AgenceMapper.java`, `ClientMapper.java`, `ContratMapper.java`, `EmployeMapper.java`, `EquipementMapper.java`, `MaintenanceMapper.java`, `PaiementMapper.java`, `ReservationMapper.java`, `VehiculeMapper.java` (`@Mapper(componentModel = "spring")`).

### Services et Contrôleurs mis à jour
- Toutes les interfaces et implémentations de services (`I*Service`, `*ServiceImpl`, `IAffectationService`, `AffectationServiceImpl`) convertissent les entités via les mappers et retournent des DTOs.
- Tous les contrôleurs REST (`*RestController`) exposent uniquement des DTOs en réponse.

---

## 5. Atelier Keywords Spring Data JPA (18 scénarios)

Toutes les recherches utilisent **uniquement des méthodes dérivées Spring Data JPA** (aucun JPQL, aucun SQL natif) et retournent des **DTOs** via les services/contrôleurs existants.

### Où les changements ont été faits
- **Repositories** (`src/main/java/tn/esprit/autoloc/repository/`) :
  - `IVehiculeRepository.java` (scénarios 1, 2, 3, 5, 6, 8, 9, 10, 11, 12, 13, 17, 18)
  - `IAgenceRepository.java` (scénarios 4, 7)
  - `IReservationRepository.java` (scénarios 14, 15)
  - `IMaintenanceRepository.java` (scénario 16)
- **Services** (`src/main/java/tn/esprit/autoloc/service/`) :
  - `IVehiculeService.java` / `VehiculeServiceImpl.java`
  - `IAgenceService.java` / `AgenceServiceImpl.java`
  - `IReservationService.java` / `ReservationServiceImpl.java`
  - `IMaintenanceService.java` / `MaintenanceServiceImpl.java`
- **Contrôleurs REST** (`src/main/java/tn/esprit/autoloc/controller/`) :
  - `VehiculeRestController.java` (`/api/vehicules/rechercher/...`)
  - `AgenceRestController.java` (`/api/agences/rechercher/...`)
  - `ReservationRestController.java` (`/api/reservations/rechercher/...`)
  - `MaintenanceRestController.java` (`/api/maintenances/rechercher/...`)

### Tableau des 18 scénarios

| N° | Scénario | Méthode Repository | Endpoint (`GET /autoloc...`) |
| :--- | :--- | :--- | :--- |
| **1** | Véhicules d'une marque précise | `findByMarque(marque)` | `/api/vehicules/rechercher/marque?marque=...` |
| **2** | Véhicules d'une catégorie donnée | `findByCategorie(categorie)` | `/api/vehicules/rechercher/categorie?categorie=...` |
| **3** | Véhicules ayant le statut `DISPONIBLE` | `findByStatut(DISPONIBLE)` | `/api/vehicules/rechercher/disponibles` |
| **4** | Agences situées dans une ville donnée | `findByVille(ville)` | `/api/agences/rechercher/ville?ville=...` |
| **5** | Véhicules dont la marque contient une chaîne | `findByMarqueContaining(marque)` | `/api/vehicules/rechercher/marque-contient?marque=...` |
| **6** | Véhicules dont le modèle commence par une chaîne | `findByModeleStartingWith(modele)` | `/api/vehicules/rechercher/modele-commence?modele=...` |
| **7** | Agences dont le nom se termine par une chaîne | `findByNomEndingWith(suffixe)` | `/api/agences/rechercher/nom-termine?suffixe=...` |
| **8** | Véhicules dont le tarif > 100 DT | `findByTarifJournalierGreaterThan(tarif)` | `/api/vehicules/rechercher/tarif-superieur?tarif=100` |
| **9** | Véhicules dont le tarif < 50 DT | `findByTarifJournalierLessThan(tarif)` | `/api/vehicules/rechercher/tarif-inferieur?tarif=50` |
| **10** | Véhicules dont le tarif ≥ 80 DT | `findByTarifJournalierGreaterThanEqual(tarif)` | `/api/vehicules/rechercher/tarif-superieur-egal?tarif=80` |
| **11** | Véhicules d'une marque ET statut `DISPONIBLE` | `findByMarqueAndStatut(marque, DISPONIBLE)` | `/api/vehicules/rechercher/marque-disponibles?marque=...` |
| **12** | Véhicules catégorie `SUV` OU `BERLINE` | `findByCategorieIn([SUV, BERLINE])` | `/api/vehicules/rechercher/suv-ou-berline` |
| **13** | Véhicules d'une marque ET tarif < 100 DT | `findByMarqueAndTarifJournalierLessThan(marque, tarif)` | `/api/vehicules/rechercher/marque-tarif-inferieur?marque=...&tarif=100` |
| **14** | Réservations avec `dateDebut` après une date | `findByDateDebutAfter(date)` | `/api/reservations/rechercher/apres-date-debut?date=YYYY-MM-DD` |
| **15** | Réservations avec `dateFin` avant une date | `findByDateFinBefore(date)` | `/api/reservations/rechercher/avant-date-fin?date=YYYY-MM-DD` |
| **16** | Maintenances avec `dateFin` entre deux dates | `findByDateFinBetween(dateDebut, dateFin)` | `/api/maintenances/rechercher/date-fin-entre?dateDebut=YYYY-MM-DD&dateFin=YYYY-MM-DD` |
| **17** | Véhicules disponibles triés par tarif croissant | `findByStatutOrderByTarifJournalierAsc(DISPONIBLE)` | `/api/vehicules/rechercher/disponibles-tarif-asc` |
| **18** | Véhicules triés par tarif décroissant | `findAllByOrderByTarifJournalierDesc()` | `/api/vehicules/rechercher/tarif-desc` |

---

## 6. Atelier JPQL (`@Query`)

Les 4 requêtes JPQL de l'atelier ont été ajoutées dans `IVehiculeRepository` et `IReservationRepository`, puis exposées via les services et contrôleurs existants avec retour en **DTO** (`VehiculeDTO`, `ReservationDTO` et `StatistiqueCountDTO`).

- **Nouveau DTO** : `src/main/java/tn/esprit/autoloc/dto/StatistiqueCountDTO.java` (`id`, `libelle`, `nombre`)

| Besoin | Méthode Repository (`@Query` JPQL) | Endpoint (`GET /autoloc...`) |
| :--- | :--- | :--- |
| Véhicules d'une agence donnée | `getVehiculesByAgence(Long idAgence)` | `/api/vehicules/agence/{idAgence}` |
| Réservations effectuées par un client | `getReservationsByClient(Long idClient)` | `/api/reservations/client/{idClient}` |
| Nombre de véhicules par agence | `countVehiculesByAgence()` | `/api/vehicules/statistiques/par-agence` |
| Nombre de réservations par client | `countReservationsByClient()` | `/api/reservations/statistiques/par-client` |
