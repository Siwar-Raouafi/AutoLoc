package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.repository.IMaintenanceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final MaintenanceMapper maintenanceMapper;

    @Override
    @Transactional
    public MaintenanceDTO ajouterMaintenance(MaintenanceDTO maintenanceDTO) {
        Maintenance maintenance = maintenanceMapper.toEntity(maintenanceDTO);
        maintenance.setIdMaintenance(null);
        if (maintenanceDTO.getIdVehicule() != null) {
            Vehicule vehicule = vehiculeRepository.findById(maintenanceDTO.getIdVehicule())
                    .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + maintenanceDTO.getIdVehicule()));
            maintenance.setVehicule(vehicule);
        }
        return maintenanceMapper.toDto(maintenanceRepository.save(maintenance));
    }

    @Override
    @Transactional
    public MaintenanceDTO modifierMaintenance(Long idMaintenance, MaintenanceDTO maintenanceDTO) {
        Maintenance existante = findMaintenanceEntity(idMaintenance);
        existante.setDateDebut(maintenanceDTO.getDateDebut());
        existante.setDateFin(maintenanceDTO.getDateFin());
        existante.setDescription(maintenanceDTO.getDescription());
        if (maintenanceDTO.getIdVehicule() != null) {
            Vehicule vehicule = vehiculeRepository.findById(maintenanceDTO.getIdVehicule())
                    .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + maintenanceDTO.getIdVehicule()));
            existante.setVehicule(vehicule);
        }
        return maintenanceMapper.toDto(maintenanceRepository.save(existante));
    }

    @Override
    @Transactional(readOnly = true)
    public MaintenanceDTO recupererMaintenance(Long idMaintenance) {
        return maintenanceMapper.toDto(findMaintenanceEntity(idMaintenance));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaintenanceDTO> recupererToutesLesMaintenances() {
        return maintenanceMapper.toDtoList(maintenanceRepository.findAll());
    }

    @Override
    @Transactional
    public void supprimerMaintenance(Long idMaintenance) {
        findMaintenanceEntity(idMaintenance);
        maintenanceRepository.deleteById(idMaintenance);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaintenanceDTO> rechercherParDateFinEntre(LocalDate dateDebut, LocalDate dateFin) {
        return maintenanceMapper.toDtoList(maintenanceRepository.findByDateFinBetween(dateDebut, dateFin));
    }

    private Maintenance findMaintenanceEntity(Long idMaintenance) {
        return maintenanceRepository.findById(idMaintenance)
                .orElseThrow(() -> new EntityNotFoundException("Maintenance introuvable : " + idMaintenance));
    }
}
