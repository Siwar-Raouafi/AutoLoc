package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.ClientDTO;
import tn.esprit.autoloc.dto.ClientRequestDTO;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@Tag(name = "Gestion Client")
@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientRestController {

    private final IClientService clientService;

    @Operation(description = "Ajouter un nouveau client")
    @PostMapping
    public ResponseEntity<ClientDTO> ajouter(@RequestBody ClientRequestDTO clientDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.ajouterClient(clientDTO));
    }

    @Operation(description = "Récupérer tous les clients")
    @GetMapping
    public List<ClientDTO> recupererTous() {
        return clientService.recupererTousLesClients();
    }

    @Operation(description = "Récupérer un client par son identifiant")
    @GetMapping("/{id}")
    public ClientDTO recuperer(@PathVariable Long id) {
        return clientService.recupererClient(id);
    }

    @Operation(description = "Modifier un client existant")
    @PutMapping("/{id}")
    public ClientDTO modifier(@PathVariable Long id, @RequestBody ClientRequestDTO clientDTO) {
        return clientService.modifierClient(id, clientDTO);
    }

    @Operation(description = "Supprimer un client par son identifiant")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        clientService.supprimerClient(id);
        return ResponseEntity.noContent().build();
    }
}
