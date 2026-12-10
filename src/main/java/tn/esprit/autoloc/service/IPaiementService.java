package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.PaiementDTO;

import java.util.List;

public interface IPaiementService {
    PaiementDTO ajouterPaiement(PaiementDTO paiementDTO);

    PaiementDTO modifierPaiement(Long idPaiement, PaiementDTO paiementDTO);

    PaiementDTO recupererPaiement(Long idPaiement);

    List<PaiementDTO> recupererTousLesPaiements();

    void supprimerPaiement(Long idPaiement);
}
