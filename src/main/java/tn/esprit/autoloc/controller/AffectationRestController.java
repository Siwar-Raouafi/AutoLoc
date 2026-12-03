package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.affectation.IAffectationService;

@Tag(name = "Gestion Affectations et Désaffectations")
@RestController
@RequestMapping("/api/affectations")
@RequiredArgsConstructor
public class AffectationRestController {

    private final IAffectationService affectationService;

    // 1. Employe <-> Agence
    @Operation(description = "Affecter un employé à une agence")
    @PutMapping("/employes/{idEmploye}/agences/{idAgence}")
    public Employe affecterEmploye(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return affectationService.affecterEmploye(idEmploye, idAgence);
    }

    @Operation(description = "Désaffecter un employé de son agence actuelle")
    @PutMapping("/employes/{idEmploye}/desaffecter")
    public Employe desaffecterEmploye(@PathVariable Long idEmploye) {
        return affectationService.desaffecterEmploye(idEmploye);
    }

    // 2. Vehicule <-> Agence
    @Operation(description = "Affecter un véhicule à une agence")
    @PutMapping("/vehicules/{idVehicule}/agences/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return affectationService.affecterVehicule(idVehicule, idAgence);
    }

    @Operation(description = "Désaffecter un véhicule de son agence actuelle")
    @PutMapping("/vehicules/{idVehicule}/desaffecter")
    public Vehicule desaffecterVehicule(@PathVariable Long idVehicule) {
        return affectationService.desaffecterVehicule(idVehicule);
    }

    // 3. Vehicule <-> Equipement
    @Operation(description = "Affecter un équipement à un véhicule")
    @PutMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return affectationService.affecterEquipement(idVehicule, idEquipement);
    }

    @Operation(description = "Désaffecter un équipement d'un véhicule")
    @DeleteMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return affectationService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // 4. Maintenance <-> Vehicule
    @Operation(description = "Affecter une maintenance à un véhicule")
    @PutMapping("/maintenances/{idMaintenance}/vehicules/{idVehicule}")
    public Maintenance affecterMaintenanceVehicule(@PathVariable Long idMaintenance, @PathVariable Long idVehicule) {
        return affectationService.affecterMaintenanceVehicule(idMaintenance, idVehicule);
    }

    @Operation(description = "Désaffecter une maintenance de son véhicule")
    @PutMapping("/maintenances/{idMaintenance}/desaffecter")
    public Maintenance desaffecterMaintenanceVehicule(@PathVariable Long idMaintenance) {
        return affectationService.desaffecterMaintenanceVehicule(idMaintenance);
    }

    // 5. Reservation <-> Client
    @Operation(description = "Affecter une réservation à un client")
    @PutMapping("/reservations/{idReservation}/clients/{idClient}")
    public Reservation affecterReservationClient(@PathVariable Long idReservation, @PathVariable Long idClient) {
        return affectationService.affecterReservationClient(idReservation, idClient);
    }

    @Operation(description = "Désaffecter une réservation de son client")
    @PutMapping("/reservations/{idReservation}/client/desaffecter")
    public Reservation desaffecterReservationClient(@PathVariable Long idReservation) {
        return affectationService.desaffecterReservationClient(idReservation);
    }

    // 6. Reservation <-> Vehicule
    @Operation(description = "Affecter une réservation à un véhicule")
    @PutMapping("/reservations/{idReservation}/vehicules/{idVehicule}")
    public Reservation affecterReservationVehicule(@PathVariable Long idReservation, @PathVariable Long idVehicule) {
        return affectationService.affecterReservationVehicule(idReservation, idVehicule);
    }

    @Operation(description = "Désaffecter une réservation de son véhicule")
    @PutMapping("/reservations/{idReservation}/vehicule/desaffecter")
    public Reservation desaffecterReservationVehicule(@PathVariable Long idReservation) {
        return affectationService.desaffecterReservationVehicule(idReservation);
    }

    // 7. Contrat <-> Reservation
    @Operation(description = "Affecter un contrat à une réservation")
    @PutMapping("/contrats/{idContrat}/reservations/{idReservation}")
    public Contrat affecterContratReservation(@PathVariable Long idContrat, @PathVariable Long idReservation) {
        return affectationService.affecterContratReservation(idContrat, idReservation);
    }

    @Operation(description = "Désaffecter un contrat de sa réservation")
    @PutMapping("/contrats/{idContrat}/desaffecter")
    public Contrat desaffecterContratReservation(@PathVariable Long idContrat) {
        return affectationService.desaffecterContratReservation(idContrat);
    }

    // 8. Paiement <-> Contrat
    @Operation(description = "Affecter un paiement à un contrat")
    @PutMapping("/paiements/{idPaiement}/contrats/{idContrat}")
    public Paiement affecterPaiementContrat(@PathVariable Long idPaiement, @PathVariable Long idContrat) {
        return affectationService.affecterPaiementContrat(idPaiement, idContrat);
    }

    @Operation(description = "Désaffecter un paiement de son contrat")
    @PutMapping("/paiements/{idPaiement}/desaffecter")
    public Paiement desaffecterPaiementContrat(@PathVariable Long idPaiement) {
        return affectationService.desaffecterPaiementContrat(idPaiement);
    }
}
