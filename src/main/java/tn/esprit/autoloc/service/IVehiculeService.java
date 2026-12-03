package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;

import java.util.List;

public interface IVehiculeService {
    VehiculeDTO ajouterVehicule(Vehicule vehicule);

    VehiculeDTO modifierVehicule(Long idVehicule, Vehicule vehicule);

    VehiculeDTO recupererVehicule(Long idVehicule);

    List<VehiculeDTO> recupererTousLesVehicules();

    void supprimerVehicule(Long idVehicule);
}
