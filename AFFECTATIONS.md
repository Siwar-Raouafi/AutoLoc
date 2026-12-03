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
