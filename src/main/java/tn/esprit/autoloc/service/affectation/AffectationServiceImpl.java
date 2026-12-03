package tn.esprit.autoloc.service.affectation;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.ContratDTO;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.dto.PaiementDTO;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.mapper.ContratMapper;
import tn.esprit.autoloc.mapper.EmployeMapper;
import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.mapper.PaiementMapper;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IMaintenanceRepository;
import tn.esprit.autoloc.repository.IPaiementRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

@Service
@RequiredArgsConstructor
public class AffectationServiceImpl implements IAffectationService {

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;
    private final IMaintenanceRepository maintenanceRepository;
    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IContratRepository contratRepository;
    private final IPaiementRepository paiementRepository;

    private final EmployeMapper employeMapper;
    private final VehiculeMapper vehiculeMapper;
    private final MaintenanceMapper maintenanceMapper;
    private final ReservationMapper reservationMapper;
    private final ContratMapper contratMapper;
    private final PaiementMapper paiementMapper;

    // 1. @ManyToOne : Employe <-> Agence
    @Override
    @Transactional
    public EmployeDTO affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = findEmploye(idEmploye);
        Agence nouvelleAgence = findAgence(idAgence);

        if (employe.getAgence() != null) {
            employe.getAgence().getEmployes().removeIf(e -> e.getIdEmploye().equals(idEmploye));
        }

        employe.setAgence(nouvelleAgence);
        if (nouvelleAgence.getEmployes().stream().noneMatch(e -> e.getIdEmploye().equals(idEmploye))) {
            nouvelleAgence.getEmployes().add(employe);
        }
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    @Transactional
    public EmployeDTO desaffecterEmploye(Long idEmploye) {
        Employe employe = findEmploye(idEmploye);
        Agence ancienneAgence = employe.getAgence();
        if (ancienneAgence != null) {
            ancienneAgence.getEmployes().removeIf(e -> e.getIdEmploye().equals(idEmploye));
            employe.setAgence(null);
        }
        return employeMapper.toDto(employeRepository.save(employe));
    }

    // 2. @ManyToOne : Vehicule <-> Agence
    @Override
    @Transactional
    public VehiculeDTO affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = findVehicule(idVehicule);
        Agence nouvelleAgence = findAgence(idAgence);

        if (vehicule.getAgence() != null) {
            vehicule.getAgence().getVehicules().removeIf(v -> v.getIdVehicule().equals(idVehicule));
        }

        vehicule.setAgence(nouvelleAgence);
        if (nouvelleAgence.getVehicules().stream().noneMatch(v -> v.getIdVehicule().equals(idVehicule))) {
            nouvelleAgence.getVehicules().add(vehicule);
        }
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeDTO desaffecterVehicule(Long idVehicule) {
        Vehicule vehicule = findVehicule(idVehicule);
        Agence ancienneAgence = vehicule.getAgence();
        if (ancienneAgence != null) {
            ancienneAgence.getVehicules().removeIf(v -> v.getIdVehicule().equals(idVehicule));
            vehicule.setAgence(null);
        }
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    // 3. @ManyToMany : Vehicule <-> Equipement
    @Override
    @Transactional
    public VehiculeDTO affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findVehicule(idVehicule);
        Equipement equipement = findEquipement(idEquipement);

        if (vehicule.getEquipements().stream().noneMatch(eq -> eq.getIdEquipement().equals(idEquipement))) {
            vehicule.getEquipements().add(equipement);
        }
        if (equipement.getVehicules().stream().noneMatch(v -> v.getIdVehicule().equals(idVehicule))) {
            equipement.getVehicules().add(vehicule);
        }
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeDTO desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findVehicule(idVehicule);
        Equipement equipement = findEquipement(idEquipement);

        vehicule.getEquipements().removeIf(eq -> eq.getIdEquipement().equals(idEquipement));
        equipement.getVehicules().removeIf(v -> v.getIdVehicule().equals(idVehicule));

        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    // 4. @ManyToOne : Maintenance <-> Vehicule
    @Override
    @Transactional
    public MaintenanceDTO affecterMaintenanceVehicule(Long idMaintenance, Long idVehicule) {
        Maintenance maintenance = findMaintenance(idMaintenance);
        Vehicule nouveauVehicule = findVehicule(idVehicule);

        if (maintenance.getVehicule() != null) {
            maintenance.getVehicule().getMaintenances().removeIf(m -> m.getIdMaintenance().equals(idMaintenance));
        }

        maintenance.setVehicule(nouveauVehicule);
        if (nouveauVehicule.getMaintenances().stream().noneMatch(m -> m.getIdMaintenance().equals(idMaintenance))) {
            nouveauVehicule.getMaintenances().add(maintenance);
        }
        return maintenanceMapper.toDto(maintenanceRepository.save(maintenance));
    }

    @Override
    @Transactional
    public MaintenanceDTO desaffecterMaintenanceVehicule(Long idMaintenance) {
        Maintenance maintenance = findMaintenance(idMaintenance);
        Vehicule ancienVehicule = maintenance.getVehicule();
        if (ancienVehicule != null) {
            ancienVehicule.getMaintenances().removeIf(m -> m.getIdMaintenance().equals(idMaintenance));
            maintenance.setVehicule(null);
        }
        return maintenanceMapper.toDto(maintenanceRepository.save(maintenance));
    }

    // 5. @ManyToOne : Reservation <-> Client
    @Override
    @Transactional
    public ReservationDTO affecterReservationClient(Long idReservation, Long idClient) {
        Reservation reservation = findReservation(idReservation);
        Client nouveauClient = clientRepository.findById(idClient)
                .orElseThrow(() -> new EntityNotFoundException("Client introuvable : " + idClient));

        if (reservation.getClient() != null) {
            reservation.getClient().getReservations().removeIf(r -> r.getIdReservation().equals(idReservation));
        }

        reservation.setClient(nouveauClient);
        if (nouveauClient.getReservations().stream().noneMatch(r -> r.getIdReservation().equals(idReservation))) {
            nouveauClient.getReservations().add(reservation);
        }
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    @Override
    @Transactional
    public ReservationDTO desaffecterReservationClient(Long idReservation) {
        Reservation reservation = findReservation(idReservation);
        Client ancienClient = reservation.getClient();
        if (ancienClient != null) {
            ancienClient.getReservations().removeIf(r -> r.getIdReservation().equals(idReservation));
            reservation.setClient(null);
        }
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    // 6. @ManyToOne : Reservation <-> Vehicule
    @Override
    @Transactional
    public ReservationDTO affecterReservationVehicule(Long idReservation, Long idVehicule) {
        Reservation reservation = findReservation(idReservation);
        Vehicule nouveauVehicule = findVehicule(idVehicule);

        if (reservation.getVehicule() != null) {
            reservation.getVehicule().getReservations().removeIf(r -> r.getIdReservation().equals(idReservation));
        }

        reservation.setVehicule(nouveauVehicule);
        if (nouveauVehicule.getReservations().stream().noneMatch(r -> r.getIdReservation().equals(idReservation))) {
            nouveauVehicule.getReservations().add(reservation);
        }
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    @Override
    @Transactional
    public ReservationDTO desaffecterReservationVehicule(Long idReservation) {
        Reservation reservation = findReservation(idReservation);
        Vehicule ancienVehicule = reservation.getVehicule();
        if (ancienVehicule != null) {
            ancienVehicule.getReservations().removeIf(r -> r.getIdReservation().equals(idReservation));
            reservation.setVehicule(null);
        }
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    // 7. @OneToOne : Contrat <-> Reservation
    @Override
    @Transactional
    public ContratDTO affecterContratReservation(Long idContrat, Long idReservation) {
        Contrat contrat = findContrat(idContrat);
        Reservation nouvelleReservation = findReservation(idReservation);

        if (nouvelleReservation.getContrat() != null
                && !nouvelleReservation.getContrat().getIdContrat().equals(idContrat)) {
            throw new IllegalArgumentException("La réservation " + idReservation + " possède déjà un contrat.");
        }

        if (contrat.getReservation() != null) {
            contrat.getReservation().setContrat(null);
        }

        contrat.setReservation(nouvelleReservation);
        nouvelleReservation.setContrat(contrat);
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    @Transactional
    public ContratDTO desaffecterContratReservation(Long idContrat) {
        Contrat contrat = findContrat(idContrat);
        Reservation ancienneReservation = contrat.getReservation();
        if (ancienneReservation != null) {
            ancienneReservation.setContrat(null);
            contrat.setReservation(null);
        }
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    // 8. @ManyToOne : Paiement <-> Contrat
    @Override
    @Transactional
    public PaiementDTO affecterPaiementContrat(Long idPaiement, Long idContrat) {
        Paiement paiement = findPaiement(idPaiement);
        Contrat nouveauContrat = findContrat(idContrat);

        if (paiement.getContrat() != null) {
            paiement.getContrat().getPaiements().removeIf(p -> p.getIdPaiement().equals(idPaiement));
        }

        paiement.setContrat(nouveauContrat);
        if (nouveauContrat.getPaiements().stream().noneMatch(p -> p.getIdPaiement().equals(idPaiement))) {
            nouveauContrat.getPaiements().add(paiement);
        }
        return paiementMapper.toDto(paiementRepository.save(paiement));
    }

    @Override
    @Transactional
    public PaiementDTO desaffecterPaiementContrat(Long idPaiement) {
        Paiement paiement = findPaiement(idPaiement);
        Contrat ancienContrat = paiement.getContrat();
        if (ancienContrat != null) {
            ancienContrat.getPaiements().removeIf(p -> p.getIdPaiement().equals(idPaiement));
            paiement.setContrat(null);
        }
        return paiementMapper.toDto(paiementRepository.save(paiement));
    }

    private Employe findEmploye(Long idEmploye) {
        return employeRepository.findById(idEmploye)
                .orElseThrow(() -> new EntityNotFoundException("Employe introuvable : " + idEmploye));
    }

    private Agence findAgence(Long idAgence) {
        return agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + idAgence));
    }

    private Vehicule findVehicule(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
    }

    private Equipement findEquipement(Long idEquipement) {
        return equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + idEquipement));
    }

    private Maintenance findMaintenance(Long idMaintenance) {
        return maintenanceRepository.findById(idMaintenance)
                .orElseThrow(() -> new EntityNotFoundException("Maintenance introuvable : " + idMaintenance));
    }

    private Reservation findReservation(Long idReservation) {
        return reservationRepository.findById(idReservation)
                .orElseThrow(() -> new EntityNotFoundException("Reservation introuvable : " + idReservation));
    }

    private Contrat findContrat(Long idContrat) {
        return contratRepository.findById(idContrat)
                .orElseThrow(() -> new EntityNotFoundException("Contrat introuvable : " + idContrat));
    }

    private Paiement findPaiement(Long idPaiement) {
        return paiementRepository.findById(idPaiement)
                .orElseThrow(() -> new EntityNotFoundException("Paiement introuvable : " + idPaiement));
    }
}
