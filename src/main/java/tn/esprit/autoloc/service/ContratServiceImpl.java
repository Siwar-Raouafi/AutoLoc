package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ContratDTO;
import tn.esprit.autoloc.mapper.ContratMapper;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IReservationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;
    private final ContratMapper contratMapper;

    @Override
    @Transactional
    public ContratDTO ajouterContrat(ContratDTO contratDTO) {
        Contrat contrat = contratMapper.toEntity(contratDTO);
        contrat.setIdContrat(null);
        if (contratDTO.getIdReservation() != null) {
            Reservation reservation = reservationRepository.findById(contratDTO.getIdReservation())
                    .orElseThrow(() -> new EntityNotFoundException("Reservation introuvable : " + contratDTO.getIdReservation()));
            contrat.setReservation(reservation);
        }
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    @Transactional
    public ContratDTO modifierContrat(Long idContrat, ContratDTO contratDTO) {
        Contrat existant = findContratEntity(idContrat);
        existant.setDateSignature(contratDTO.getDateSignature());
        existant.setMontantTotal(contratDTO.getMontantTotal());
        existant.setValide(contratDTO.isValide());
        if (contratDTO.getIdReservation() != null) {
            Reservation reservation = reservationRepository.findById(contratDTO.getIdReservation())
                    .orElseThrow(() -> new EntityNotFoundException("Reservation introuvable : " + contratDTO.getIdReservation()));
            existant.setReservation(reservation);
        }
        return contratMapper.toDto(contratRepository.save(existant));
    }

    @Override
    @Transactional(readOnly = true)
    public ContratDTO recupererContrat(Long idContrat) {
        return contratMapper.toDto(findContratEntity(idContrat));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContratDTO> recupererTousLesContrats() {
        return contratMapper.toDtoList(contratRepository.findAll());
    }

    @Override
    @Transactional
    public void supprimerContrat(Long idContrat) {
        findContratEntity(idContrat);
        contratRepository.deleteById(idContrat);
    }

    private Contrat findContratEntity(Long idContrat) {
        return contratRepository.findById(idContrat)
                .orElseThrow(() -> new EntityNotFoundException("Contrat introuvable : " + idContrat));
    }
}
