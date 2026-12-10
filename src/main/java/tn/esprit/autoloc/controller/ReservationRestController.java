package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.StatistiqueCountDTO;
import tn.esprit.autoloc.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Gestion Reservation")
@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationRestController {

    private final IReservationService reservationService;

    @Operation(description = "Ajouter une nouvelle réservation")
    @PostMapping
    public ResponseEntity<ReservationDTO> ajouter(@RequestBody Reservation reservation) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.ajouterReservation(reservation));
    }

    @Operation(description = "Récupérer toutes les réservations")
    @GetMapping
    public List<ReservationDTO> recupererTous() {
        return reservationService.recupererToutesLesReservations();
    }

    @Operation(description = "Récupérer une réservation par son identifiant")
    @GetMapping("/{id}")
    public ReservationDTO recuperer(@PathVariable Long id) {
        return reservationService.recupererReservation(id);
    }

    @Operation(description = "Modifier une réservation existante")
    @PutMapping("/{id}")
    public ReservationDTO modifier(@PathVariable Long id, @RequestBody Reservation reservation) {
        return reservationService.modifierReservation(id, reservation);
    }

    @Operation(description = "Supprimer une réservation par son identifiant")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        reservationService.supprimerReservation(id);
        return ResponseEntity.noContent().build();
    }

    // --- Atelier Keywords ---

    @Operation(description = "Scénario 14 : Rechercher les réservations dont la date de début est postérieure à une date donnée")
    @GetMapping("/rechercher/apres-date-debut")
    public List<ReservationDTO> rechercherApresDateDebut(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.rechercherApresDateDebut(date);
    }

    @Operation(description = "Scénario 15 : Rechercher les réservations dont la date de fin est antérieure à une date donnée")
    @GetMapping("/rechercher/avant-date-fin")
    public List<ReservationDTO> rechercherAvantDateFin(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.rechercherAvantDateFin(date);
    }

    // --- Atelier JPQL ---

    @Operation(description = "JPQL : Afficher les réservations effectuées par un client")
    @GetMapping("/client/{idClient}")
    public List<ReservationDTO> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @Operation(description = "JPQL : Compter le nombre de réservations effectuées par chaque client")
    @GetMapping("/statistiques/par-client")
    public List<StatistiqueCountDTO> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}
