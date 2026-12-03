package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.dto.PaiementDTO;
import tn.esprit.autoloc.mapper.PaiementMapper;
import tn.esprit.autoloc.repository.IPaiementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiementService {

    private final IPaiementRepository paiementRepository;
    private final PaiementMapper paiementMapper;

    @Override
    @Transactional
    public PaiementDTO ajouterPaiement(Paiement paiement) {
        return paiementMapper.toDto(paiementRepository.save(paiement));
    }

    @Override
    @Transactional
    public PaiementDTO modifierPaiement(Long idPaiement, Paiement paiement) {
        Paiement existant = findPaiementEntity(idPaiement);
        existant.setMontant(paiement.getMontant());
        existant.setDatePaiement(paiement.getDatePaiement());
        existant.setModePaiement(paiement.getModePaiement());
        if (paiement.getContrat() != null) {
            existant.setContrat(paiement.getContrat());
        }
        return paiementMapper.toDto(paiementRepository.save(existant));
    }

    @Override
    @Transactional(readOnly = true)
    public PaiementDTO recupererPaiement(Long idPaiement) {
        return paiementMapper.toDto(findPaiementEntity(idPaiement));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaiementDTO> recupererTousLesPaiements() {
        return paiementMapper.toDtoList(paiementRepository.findAll());
    }

    @Override
    @Transactional
    public void supprimerPaiement(Long idPaiement) {
        findPaiementEntity(idPaiement);
        paiementRepository.deleteById(idPaiement);
    }

    private Paiement findPaiementEntity(Long idPaiement) {
        return paiementRepository.findById(idPaiement)
                .orElseThrow(() -> new EntityNotFoundException("Paiement introuvable : " + idPaiement));
    }
}
