package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientDTO;

import java.util.List;

public interface IClientService {
    ClientDTO ajouterClient(Client client);

    ClientDTO modifierClient(Long idClient, Client client);

    ClientDTO recupererClient(Long idClient);

    List<ClientDTO> recupererTousLesClients();

    void supprimerClient(Long idClient);
}
