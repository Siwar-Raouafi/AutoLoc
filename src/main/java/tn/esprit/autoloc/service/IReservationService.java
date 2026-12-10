package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.StatistiqueCountDTO;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    ReservationDTO ajouterReservation(Reservation reservation);

    ReservationDTO modifierReservation(Long idReservation, Reservation reservation);

    ReservationDTO recupererReservation(Long idReservation);

    List<ReservationDTO> recupererToutesLesReservations();

    void supprimerReservation(Long idReservation);

    // Atelier Keywords (Scénarios 14, 15)
    List<ReservationDTO> rechercherApresDateDebut(LocalDate date);

    List<ReservationDTO> rechercherAvantDateFin(LocalDate date);

    // Atelier JPQL
    List<ReservationDTO> getReservationsByClient(Long idClient);

    List<StatistiqueCountDTO> countReservationsByClient();
}
