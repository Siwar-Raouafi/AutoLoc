package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.ClientDTO;
import tn.esprit.autoloc.dto.ClientRequestDTO;

import java.util.List;

public interface IClientService {
    ClientDTO ajouterClient(ClientRequestDTO clientDTO);

    ClientDTO modifierClient(Long idClient, ClientRequestDTO clientDTO);

    ClientDTO recupererClient(Long idClient);

    List<ClientDTO> recupererTousLesClients();

    void supprimerClient(Long idClient);
}
