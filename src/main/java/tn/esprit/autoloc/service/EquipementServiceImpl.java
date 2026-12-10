package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.dto.EquipementDTO;
import tn.esprit.autoloc.mapper.EquipementMapper;
import tn.esprit.autoloc.repository.IEquipementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementService {

    private final IEquipementRepository equipementRepository;
    private final EquipementMapper equipementMapper;

    @Override
    @Transactional
    public EquipementDTO ajouterEquipement(EquipementDTO equipementDTO) {
        Equipement equipement = equipementMapper.toEntity(equipementDTO);
        equipement.setIdEquipement(null);
        return equipementMapper.toDto(equipementRepository.save(equipement));
    }

    @Override
    @Transactional
    public EquipementDTO modifierEquipement(Long idEquipement, EquipementDTO equipementDTO) {
        Equipement existant = findEquipementEntity(idEquipement);
        existant.setLibelle(equipementDTO.getLibelle());
        return equipementMapper.toDto(equipementRepository.save(existant));
    }

    @Override
    @Transactional(readOnly = true)
    public EquipementDTO recupererEquipement(Long idEquipement) {
        return equipementMapper.toDto(findEquipementEntity(idEquipement));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EquipementDTO> recupererTousLesEquipements() {
        return equipementMapper.toDtoList(equipementRepository.findAll());
    }

    @Override
    @Transactional
    public void supprimerEquipement(Long idEquipement) {
        findEquipementEntity(idEquipement);
        equipementRepository.deleteById(idEquipement);
    }

    private Equipement findEquipementEntity(Long idEquipement) {
        return equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + idEquipement));
    }
}
