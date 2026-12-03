package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final VehiculeValidator vehiculeValidator;
    private final JournalisationService journalisationService;
    private final VehiculeMapper vehiculeMapper;

    @Override
    @Transactional
    public VehiculeDTO ajouterVehicule(Vehicule vehicule) {
        vehiculeValidator.valider(vehicule);
        journalisationService.journaliser("Ajout du véhicule : " + vehicule.getImmatriculation());
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeDTO modifierVehicule(Long idVehicule, Vehicule vehicule) {
        vehiculeValidator.valider(vehicule);
        Vehicule existant = findVehiculeEntity(idVehicule);
        existant.setImmatriculation(vehicule.getImmatriculation());
        existant.setMarque(vehicule.getMarque());
        existant.setModele(vehicule.getModele());
        existant.setCategorie(vehicule.getCategorie());
        existant.setTarifJournalier(vehicule.getTarifJournalier());
        existant.setStatut(vehicule.getStatut());
        if (vehicule.getAgence() != null) {
            existant.setAgence(vehicule.getAgence());
        }
        journalisationService.journaliser("Modification du véhicule id=" + idVehicule);
        return vehiculeMapper.toDto(vehiculeRepository.save(existant));
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeDTO recupererVehicule(Long idVehicule) {
        return vehiculeMapper.toDto(findVehiculeEntity(idVehicule));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> recupererTousLesVehicules() {
        return vehiculeMapper.toDtoList(vehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public void supprimerVehicule(Long idVehicule) {
        findVehiculeEntity(idVehicule);
        journalisationService.journaliser("Suppression du véhicule id=" + idVehicule);
        vehiculeRepository.deleteById(idVehicule);
    }

    private Vehicule findVehiculeEntity(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
    }
}
