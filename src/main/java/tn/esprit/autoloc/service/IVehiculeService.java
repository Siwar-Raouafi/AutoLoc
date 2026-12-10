package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.StatistiqueCountDTO;
import tn.esprit.autoloc.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    VehiculeDTO ajouterVehicule(Vehicule vehicule);

    VehiculeDTO modifierVehicule(Long idVehicule, Vehicule vehicule);

    VehiculeDTO recupererVehicule(Long idVehicule);

    List<VehiculeDTO> recupererTousLesVehicules();

    void supprimerVehicule(Long idVehicule);

    // Atelier Keywords (Scénarios 1, 2, 3, 5, 6, 8, 9, 10, 11, 12, 13, 17, 18)
    List<VehiculeDTO> rechercherParMarque(String marque);

    List<VehiculeDTO> rechercherParCategorie(CategorieVehicule categorie);

    List<VehiculeDTO> rechercherVehiculesDisponibles();

    List<VehiculeDTO> rechercherParMarqueContenant(String marque);

    List<VehiculeDTO> rechercherParModeleCommencantPar(String modele);

    List<VehiculeDTO> rechercherParTarifSuperieurA(BigDecimal tarif);

    List<VehiculeDTO> rechercherParTarifInferieurA(BigDecimal tarif);

    List<VehiculeDTO> rechercherParTarifSuperieurOuEgalA(BigDecimal tarif);

    List<VehiculeDTO> rechercherDisponiblesParMarque(String marque);

    List<VehiculeDTO> rechercherSuvOuBerline();

    List<VehiculeDTO> rechercherParMarqueEtTarifInferieurA(String marque, BigDecimal tarif);

    List<VehiculeDTO> rechercherDisponiblesTriesParTarifAsc();

    List<VehiculeDTO> rechercherTousTriesParTarifDesc();

    // Atelier JPQL
    List<VehiculeDTO> getVehiculesByAgence(Long idAgence);

    List<StatistiqueCountDTO> countVehiculesByAgence();
}
