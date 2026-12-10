package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.EquipementDTO;

import java.util.List;

public interface IEquipementService {
    EquipementDTO ajouterEquipement(EquipementDTO equipementDTO);

    EquipementDTO modifierEquipement(Long idEquipement, EquipementDTO equipementDTO);

    EquipementDTO recupererEquipement(Long idEquipement);

    List<EquipementDTO> recupererTousLesEquipements();

    void supprimerEquipement(Long idEquipement);
}
