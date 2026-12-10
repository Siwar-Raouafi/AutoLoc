package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.ContratDTO;

import java.util.List;

public interface IContratService {
    ContratDTO ajouterContrat(ContratDTO contratDTO);

    ContratDTO modifierContrat(Long idContrat, ContratDTO contratDTO);

    ContratDTO recupererContrat(Long idContrat);

    List<ContratDTO> recupererTousLesContrats();

    void supprimerContrat(Long idContrat);
}
