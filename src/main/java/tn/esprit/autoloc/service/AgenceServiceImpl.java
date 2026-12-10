package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.repository.IAgenceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    @Override
    @Transactional
    public AgenceDTO ajouterAgence(Agence agence) {
        return agenceMapper.toDto(agenceRepository.save(agence));
    }

    @Override
    @Transactional
    public AgenceDTO modifierAgence(Long idAgence, Agence agence) {
        Agence existante = findAgenceEntity(idAgence);
        existante.setNom(agence.getNom());
        existante.setVille(agence.getVille());
        existante.setAdresse(agence.getAdresse());
        existante.setTelephone(agence.getTelephone());
        return agenceMapper.toDto(agenceRepository.save(existante));
    }

    @Override
    @Transactional(readOnly = true)
    public AgenceDTO recupererAgence(Long idAgence) {
        return agenceMapper.toDto(findAgenceEntity(idAgence));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenceDTO> recupererToutesLesAgences() {
        return agenceMapper.toDtoList(agenceRepository.findAll());
    }

    @Override
    @Transactional
    public void supprimerAgence(Long idAgence) {
        findAgenceEntity(idAgence);
        agenceRepository.deleteById(idAgence);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenceDTO> rechercherParVille(String ville) {
        return agenceMapper.toDtoList(agenceRepository.findByVille(ville));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenceDTO> rechercherParNomTerminantPar(String suffixe) {
        return agenceMapper.toDtoList(agenceRepository.findByNomEndingWith(suffixe));
    }

    private Agence findAgenceEntity(Long idAgence) {
        return agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + idAgence));
    }
}
