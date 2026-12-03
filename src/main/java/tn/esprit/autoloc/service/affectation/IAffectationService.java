package tn.esprit.autoloc.service.affectation;

import tn.esprit.autoloc.dto.ContratDTO;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.dto.PaiementDTO;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.VehiculeDTO;

public interface IAffectationService {

    // Employe <-> Agence (@ManyToOne)
    EmployeDTO affecterEmploye(Long idEmploye, Long idAgence);

    EmployeDTO desaffecterEmploye(Long idEmploye);

    // Vehicule <-> Agence (@ManyToOne)
    VehiculeDTO affecterVehicule(Long idVehicule, Long idAgence);

    VehiculeDTO desaffecterVehicule(Long idVehicule);

    // Vehicule <-> Equipement (@ManyToMany)
    VehiculeDTO affecterEquipement(Long idVehicule, Long idEquipement);

    VehiculeDTO desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Maintenance <-> Vehicule (@ManyToOne)
    MaintenanceDTO affecterMaintenanceVehicule(Long idMaintenance, Long idVehicule);

    MaintenanceDTO desaffecterMaintenanceVehicule(Long idMaintenance);

    // Reservation <-> Client (@ManyToOne)
    ReservationDTO affecterReservationClient(Long idReservation, Long idClient);

    ReservationDTO desaffecterReservationClient(Long idReservation);

    // Reservation <-> Vehicule (@ManyToOne)
    ReservationDTO affecterReservationVehicule(Long idReservation, Long idVehicule);

    ReservationDTO desaffecterReservationVehicule(Long idReservation);

    // Contrat <-> Reservation (@OneToOne)
    ContratDTO affecterContratReservation(Long idContrat, Long idReservation);

    ContratDTO desaffecterContratReservation(Long idContrat);

    // Paiement <-> Contrat (@ManyToOne)
    PaiementDTO affecterPaiementContrat(Long idPaiement, Long idContrat);

    PaiementDTO desaffecterPaiementContrat(Long idPaiement);
}
