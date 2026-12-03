package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.dto.EquipementDTO;

import java.util.List;

public interface IEquipementService {
    EquipementDTO ajouterEquipement(Equipement equipement);

    EquipementDTO modifierEquipement(Long idEquipement, Equipement equipement);

    EquipementDTO recupererEquipement(Long idEquipement);

    List<EquipementDTO> recupererTousLesEquipements();

    void supprimerEquipement(Long idEquipement);
}
