package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.StatistiqueCountDTO;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final VehiculeValidator vehiculeValidator;
    private final JournalisationService journalisationService;
    private final VehiculeMapper vehiculeMapper;

    @Override
    @Transactional
    public VehiculeDTO ajouterVehicule(VehiculeDTO vehiculeDTO) {
        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeDTO);
        vehicule.setIdVehicule(null);
        if (vehiculeDTO.getIdAgence() != null) {
            Agence agence = agenceRepository.findById(vehiculeDTO.getIdAgence())
                    .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + vehiculeDTO.getIdAgence()));
            vehicule.setAgence(agence);
        }
        vehiculeValidator.valider(vehicule);
        journalisationService.journaliser("Ajout du véhicule : " + vehicule.getImmatriculation());
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeDTO modifierVehicule(Long idVehicule, VehiculeDTO vehiculeDTO) {
        Vehicule existant = findVehiculeEntity(idVehicule);
        existant.setImmatriculation(vehiculeDTO.getImmatriculation());
        existant.setMarque(vehiculeDTO.getMarque());
        existant.setModele(vehiculeDTO.getModele());
        existant.setCategorie(vehiculeDTO.getCategorie());
        existant.setTarifJournalier(vehiculeDTO.getTarifJournalier());
        existant.setStatut(vehiculeDTO.getStatut());
        if (vehiculeDTO.getIdAgence() != null) {
            Agence agence = agenceRepository.findById(vehiculeDTO.getIdAgence())
                    .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + vehiculeDTO.getIdAgence()));
            existant.setAgence(agence);
        }
        vehiculeValidator.valider(existant);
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

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParMarque(String marque) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParCategorie(CategorieVehicule categorie) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByCategorie(categorie));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherVehiculesDisponibles() {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParMarqueContenant(String marque) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByMarqueContaining(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParModeleCommencantPar(String modele) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByModeleStartingWith(modele));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParTarifSuperieurA(BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByTarifJournalierGreaterThan(tarif));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParTarifInferieurA(BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByTarifJournalierLessThan(tarif));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParTarifSuperieurOuEgalA(BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherDisponiblesParMarque(String marque) {
        return vehiculeMapper.toDtoList(
                vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherSuvOuBerline() {
        return vehiculeMapper.toDtoList(
                vehiculeRepository.findByCategorieIn(List.of(CategorieVehicule.SUV, CategorieVehicule.BERLINE)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParMarqueEtTarifInferieurA(String marque, BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherDisponiblesTriesParTarifAsc() {
        return vehiculeMapper.toDtoList(
                vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherTousTriesParTarifDesc() {
        return vehiculeMapper.toDtoList(vehiculeRepository.findAllByOrderByTarifJournalierDesc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> getVehiculesByAgence(Long idAgence) {
        return vehiculeMapper.toDtoList(vehiculeRepository.getVehiculesByAgence(idAgence));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StatistiqueCountDTO> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence().stream()
                .map(row -> new StatistiqueCountDTO(
                        ((Number) row[0]).longValue(),
                        (String) row[1],
                        ((Number) row[2]).longValue()))
                .toList();
    }

    private Vehicule findVehiculeEntity(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
    }
}
