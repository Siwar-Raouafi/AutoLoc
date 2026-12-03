package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientDTO;
import tn.esprit.autoloc.mapper.ClientMapper;
import tn.esprit.autoloc.repository.IClientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

    private final IClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    @Transactional
    public ClientDTO ajouterClient(Client client) {
        return clientMapper.toDto(clientRepository.save(client));
    }

    @Override
    @Transactional
    public ClientDTO modifierClient(Long idClient, Client client) {
        Client existant = findClientEntity(idClient);
        existant.setNom(client.getNom());
        existant.setPrenom(client.getPrenom());
        existant.setEmail(client.getEmail());
        existant.setTelephone(client.getTelephone());
        existant.setNumPermis(client.getNumPermis());
        existant.setDateInscription(client.getDateInscription());
        return clientMapper.toDto(clientRepository.save(existant));
    }

    @Override
    @Transactional(readOnly = true)
    public ClientDTO recupererClient(Long idClient) {
        return clientMapper.toDto(findClientEntity(idClient));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientDTO> recupererTousLesClients() {
        return clientMapper.toDtoList(clientRepository.findAll());
    }

    @Override
    @Transactional
    public void supprimerClient(Long idClient) {
        findClientEntity(idClient);
        clientRepository.deleteById(idClient);
    }

    private Client findClientEntity(Long idClient) {
        return clientRepository.findById(idClient)
                .orElseThrow(() -> new EntityNotFoundException("Client introuvable : " + idClient));
    }
}
