package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceDTO;

import java.util.List;

public interface IAgenceService {
    AgenceDTO ajouterAgence(Agence agence);

    AgenceDTO modifierAgence(Long idAgence, Agence agence);

    AgenceDTO recupererAgence(Long idAgence);

    List<AgenceDTO> recupererToutesLesAgences();

    void supprimerAgence(Long idAgence);

    // Atelier Keywords (Scénarios 4, 7)
    List<AgenceDTO> rechercherParVille(String ville);

    List<AgenceDTO> rechercherParNomTerminantPar(String suffixe);
}
