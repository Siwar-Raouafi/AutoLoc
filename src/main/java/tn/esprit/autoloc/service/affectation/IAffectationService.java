package tn.esprit.autoloc.service.affectation;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;

public interface IAffectationService {

    // Employe <-> Agence (@ManyToOne)
    Employe affecterEmploye(Long idEmploye, Long idAgence);

    Employe desaffecterEmploye(Long idEmploye);

    // Vehicule <-> Agence (@ManyToOne)
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule desaffecterVehicule(Long idVehicule);

    // Vehicule <-> Equipement (@ManyToMany)
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Maintenance <-> Vehicule (@ManyToOne)
    Maintenance affecterMaintenanceVehicule(Long idMaintenance, Long idVehicule);

    Maintenance desaffecterMaintenanceVehicule(Long idMaintenance);

    // Reservation <-> Client (@ManyToOne)
    Reservation affecterReservationClient(Long idReservation, Long idClient);

    Reservation desaffecterReservationClient(Long idReservation);

    // Reservation <-> Vehicule (@ManyToOne)
    Reservation affecterReservationVehicule(Long idReservation, Long idVehicule);

    Reservation desaffecterReservationVehicule(Long idReservation);

    // Contrat <-> Reservation (@OneToOne)
    Contrat affecterContratReservation(Long idContrat, Long idReservation);

    Contrat desaffecterContratReservation(Long idContrat);

    // Paiement <-> Contrat (@ManyToOne)
    Paiement affecterPaiementContrat(Long idPaiement, Long idContrat);

    Paiement desaffecterPaiementContrat(Long idPaiement);
}
