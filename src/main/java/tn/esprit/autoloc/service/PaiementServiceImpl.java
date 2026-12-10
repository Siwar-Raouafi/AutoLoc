package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.dto.PaiementDTO;
import tn.esprit.autoloc.mapper.PaiementMapper;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IPaiementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiementService {

    private final IPaiementRepository paiementRepository;
    private final IContratRepository contratRepository;
    private final PaiementMapper paiementMapper;

    @Override
    @Transactional
    public PaiementDTO ajouterPaiement(PaiementDTO paiementDTO) {
        Paiement paiement = paiementMapper.toEntity(paiementDTO);
        paiement.setIdPaiement(null);
        if (paiementDTO.getIdContrat() != null) {
            Contrat contrat = contratRepository.findById(paiementDTO.getIdContrat())
                    .orElseThrow(() -> new EntityNotFoundException("Contrat introuvable : " + paiementDTO.getIdContrat()));
            paiement.setContrat(contrat);
        }
        return paiementMapper.toDto(paiementRepository.save(paiement));
    }

    @Override
    @Transactional
    public PaiementDTO modifierPaiement(Long idPaiement, PaiementDTO paiementDTO) {
        Paiement existant = findPaiementEntity(idPaiement);
        existant.setMontant(paiementDTO.getMontant());
        existant.setDatePaiement(paiementDTO.getDatePaiement());
        existant.setModePaiement(paiementDTO.getModePaiement());
        if (paiementDTO.getIdContrat() != null) {
            Contrat contrat = contratRepository.findById(paiementDTO.getIdContrat())
                    .orElseThrow(() -> new EntityNotFoundException("Contrat introuvable : " + paiementDTO.getIdContrat()));
            existant.setContrat(contrat);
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
