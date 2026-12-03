package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.dto.ContratDTO;

import java.util.List;

public interface IContratService {
    ContratDTO ajouterContrat(Contrat contrat);

    ContratDTO modifierContrat(Long idContrat, Contrat contrat);

    ContratDTO recupererContrat(Long idContrat);

    List<ContratDTO> recupererTousLesContrats();

    void supprimerContrat(Long idContrat);
}
