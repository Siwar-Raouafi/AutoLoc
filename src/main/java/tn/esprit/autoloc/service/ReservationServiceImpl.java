package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.StatistiqueCountDTO;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.IReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    @Override
    @Transactional
    public ReservationDTO ajouterReservation(Reservation reservation) {
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    @Override
    @Transactional
    public ReservationDTO modifierReservation(Long idReservation, Reservation reservation) {
        Reservation existante = findReservationEntity(idReservation);
        existante.setDateDebut(reservation.getDateDebut());
        existante.setDateFin(reservation.getDateFin());
        existante.setStatut(reservation.getStatut());
        if (reservation.getClient() != null) {
            existante.setClient(reservation.getClient());
        }
        if (reservation.getVehicule() != null) {
            existante.setVehicule(reservation.getVehicule());
        }
        return reservationMapper.toDto(reservationRepository.save(existante));
    }

    @Override
    @Transactional(readOnly = true)
    public ReservationDTO recupererReservation(Long idReservation) {
        return reservationMapper.toDto(findReservationEntity(idReservation));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDTO> recupererToutesLesReservations() {
        return reservationMapper.toDtoList(reservationRepository.findAll());
    }

    @Override
    @Transactional
    public void supprimerReservation(Long idReservation) {
        findReservationEntity(idReservation);
        reservationRepository.deleteById(idReservation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDTO> rechercherApresDateDebut(LocalDate date) {
        return reservationMapper.toDtoList(reservationRepository.findByDateDebutAfter(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDTO> rechercherAvantDateFin(LocalDate date) {
        return reservationMapper.toDtoList(reservationRepository.findByDateFinBefore(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDTO> getReservationsByClient(Long idClient) {
        return reservationMapper.toDtoList(reservationRepository.getReservationsByClient(idClient));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StatistiqueCountDTO> countReservationsByClient() {
        return reservationRepository.countReservationsByClient().stream()
                .map(row -> new StatistiqueCountDTO(
                        ((Number) row[0]).longValue(),
                        (String) row[1],
                        ((Number) row[2]).longValue()))
                .toList();
    }

    private Reservation findReservationEntity(Long idReservation) {
        return reservationRepository.findById(idReservation)
                .orElseThrow(() -> new EntityNotFoundException("Reservation introuvable : " + idReservation));
    }
}
