package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.repository.IMaintenanceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;
    private final MaintenanceMapper maintenanceMapper;

    @Override
    @Transactional
    public MaintenanceDTO ajouterMaintenance(Maintenance maintenance) {
        return maintenanceMapper.toDto(maintenanceRepository.save(maintenance));
    }

    @Override
    @Transactional
    public MaintenanceDTO modifierMaintenance(Long idMaintenance, Maintenance maintenance) {
        Maintenance existante = findMaintenanceEntity(idMaintenance);
        existante.setDateDebut(maintenance.getDateDebut());
        existante.setDateFin(maintenance.getDateFin());
        existante.setDescription(maintenance.getDescription());
        if (maintenance.getVehicule() != null) {
            existante.setVehicule(maintenance.getVehicule());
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

    private Maintenance findMaintenanceEntity(Long idMaintenance) {
        return maintenanceRepository.findById(idMaintenance)
                .orElseThrow(() -> new EntityNotFoundException("Maintenance introuvable : " + idMaintenance));
    }
}
