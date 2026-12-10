package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@Tag(name = "Gestion Agence")
@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceRestController {

    private final IAgenceService agenceService;

    @Operation(description = "Ajouter une nouvelle agence")
    @PostMapping
    public ResponseEntity<AgenceDTO> ajouter(@RequestBody Agence agence) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agenceService.ajouterAgence(agence));
    }

    @Operation(description = "Récupérer toutes les agences")
    @GetMapping
    public List<AgenceDTO> recupererTous() {
        return agenceService.recupererToutesLesAgences();
    }

    @Operation(description = "Récupérer une agence par son identifiant")
    @GetMapping("/{id}")
    public AgenceDTO recuperer(@PathVariable Long id) {
        return agenceService.recupererAgence(id);
    }

    @Operation(description = "Modifier une agence existante")
    @PutMapping("/{id}")
    public AgenceDTO modifier(@PathVariable Long id, @RequestBody Agence agence) {
        return agenceService.modifierAgence(id, agence);
    }

    @Operation(description = "Supprimer une agence par son identifiant")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        agenceService.supprimerAgence(id);
        return ResponseEntity.noContent().build();
    }

    // --- Atelier Keywords ---

    @Operation(description = "Scénario 4 : Rechercher les agences situées dans une ville donnée")
    @GetMapping("/rechercher/ville")
    public List<AgenceDTO> rechercherParVille(@RequestParam String ville) {
        return agenceService.rechercherParVille(ville);
    }

    @Operation(description = "Scénario 7 : Rechercher les agences dont le nom se termine par une chaîne saisie")
    @GetMapping("/rechercher/nom-termine")
    public List<AgenceDTO> rechercherParNomTerminantPar(@RequestParam String suffixe) {
        return agenceService.rechercherParNomTerminantPar(suffixe);
    }
}
