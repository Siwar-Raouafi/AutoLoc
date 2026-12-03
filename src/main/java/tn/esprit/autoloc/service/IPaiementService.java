package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.dto.PaiementDTO;

import java.util.List;

public interface IPaiementService {
    PaiementDTO ajouterPaiement(Paiement paiement);

    PaiementDTO modifierPaiement(Long idPaiement, Paiement paiement);

    PaiementDTO recupererPaiement(Long idPaiement);

    List<PaiementDTO> recupererTousLesPaiements();

    void supprimerPaiement(Long idPaiement);
}
