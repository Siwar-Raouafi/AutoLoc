package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.dto.ContratDTO;
import tn.esprit.autoloc.mapper.ContratMapper;
import tn.esprit.autoloc.repository.IContratRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final ContratMapper contratMapper;

    @Override
    @Transactional
    public ContratDTO ajouterContrat(Contrat contrat) {
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    @Transactional
    public ContratDTO modifierContrat(Long idContrat, Contrat contrat) {
        Contrat existant = findContratEntity(idContrat);
        existant.setDateSignature(contrat.getDateSignature());
        existant.setMontantTotal(contrat.getMontantTotal());
        existant.setValide(contrat.isValide());
        if (contrat.getReservation() != null) {
            existant.setReservation(contrat.getReservation());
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
