package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.dto.MaintenanceDTO;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {
    MaintenanceDTO ajouterMaintenance(Maintenance maintenance);

    MaintenanceDTO modifierMaintenance(Long idMaintenance, Maintenance maintenance);

    MaintenanceDTO recupererMaintenance(Long idMaintenance);

    List<MaintenanceDTO> recupererToutesLesMaintenances();

    void supprimerMaintenance(Long idMaintenance);

    // Atelier Keywords (Scénario 16)
    List<MaintenanceDTO> rechercherParDateFinEntre(LocalDate dateDebut, LocalDate dateFin);
}
