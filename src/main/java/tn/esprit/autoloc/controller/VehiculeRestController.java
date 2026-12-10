package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.StatistiqueCountDTO;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Gestion Vehicule")
@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(description = "Ajouter un nouveau véhicule dans la base de données")
    @PostMapping
    public ResponseEntity<VehiculeDTO> ajouter(@RequestBody Vehicule vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehiculeService.ajouterVehicule(vehicule));
    }

    @Operation(description = "Récupérer tous les véhicules de la base de données")
    @GetMapping
    public List<VehiculeDTO> recupererTous() {
        return vehiculeService.recupererTousLesVehicules();
    }

    @Operation(description = "Récupérer un véhicule par son identifiant")
    @GetMapping("/{id}")
    public VehiculeDTO recuperer(@PathVariable Long id) {
        return vehiculeService.recupererVehicule(id);
    }

    @Operation(description = "Modifier un véhicule existant")
    @PutMapping("/{id}")
    public VehiculeDTO modifier(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(id, vehicule);
    }

    @Operation(description = "Supprimer un véhicule par son identifiant")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
        return ResponseEntity.noContent().build();
    }

    // --- Atelier Keywords ---

    @Operation(description = "Scénario 1 : Rechercher tous les véhicules ayant une marque précise")
    @GetMapping("/rechercher/marque")
    public List<VehiculeDTO> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @Operation(description = "Scénario 2 : Rechercher tous les véhicules d'une catégorie donnée")
    @GetMapping("/rechercher/categorie")
    public List<VehiculeDTO> rechercherParCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @Operation(description = "Scénario 3 : Rechercher les véhicules ayant le statut DISPONIBLE")
    @GetMapping("/rechercher/disponibles")
    public List<VehiculeDTO> rechercherDisponibles() {
        return vehiculeService.rechercherVehiculesDisponibles();
    }

    @Operation(description = "Scénario 5 : Rechercher les véhicules dont la marque contient une chaîne")
    @GetMapping("/rechercher/marque-contient")
    public List<VehiculeDTO> rechercherParMarqueContenant(@RequestParam String marque) {
        return vehiculeService.rechercherParMarqueContenant(marque);
    }

    @Operation(description = "Scénario 6 : Rechercher les véhicules dont le modèle commence par une chaîne")
    @GetMapping("/rechercher/modele-commence")
    public List<VehiculeDTO> rechercherParModeleCommencantPar(@RequestParam String modele) {
        return vehiculeService.rechercherParModeleCommencantPar(modele);
    }

    @Operation(description = "Scénario 8 : Rechercher les véhicules dont le tarif est supérieur à 100 DT")
    @GetMapping("/rechercher/tarif-superieur")
    public List<VehiculeDTO> rechercherTarifSuperieurA(@RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.rechercherParTarifSuperieurA(tarif);
    }

    @Operation(description = "Scénario 9 : Rechercher les véhicules dont le tarif est inférieur à 50 DT")
    @GetMapping("/rechercher/tarif-inferieur")
    public List<VehiculeDTO> rechercherTarifInferieurA(@RequestParam(defaultValue = "50") BigDecimal tarif) {
        return vehiculeService.rechercherParTarifInferieurA(tarif);
    }

    @Operation(description = "Scénario 10 : Rechercher les véhicules dont le tarif est supérieur ou égal à 80 DT")
    @GetMapping("/rechercher/tarif-superieur-egal")
    public List<VehiculeDTO> rechercherTarifSuperieurOuEgalA(@RequestParam(defaultValue = "80") BigDecimal tarif) {
        return vehiculeService.rechercherParTarifSuperieurOuEgalA(tarif);
    }

    @Operation(description = "Scénario 11 : Rechercher les véhicules d'une marque donnée ET ayant le statut DISPONIBLE")
    @GetMapping("/rechercher/marque-disponibles")
    public List<VehiculeDTO> rechercherDisponiblesParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherDisponiblesParMarque(marque);
    }

    @Operation(description = "Scénario 12 : Rechercher les véhicules appartenant à la catégorie SUV ou BERLINE")
    @GetMapping("/rechercher/suv-ou-berline")
    public List<VehiculeDTO> rechercherSuvOuBerline() {
        return vehiculeService.rechercherSuvOuBerline();
    }

    @Operation(description = "Scénario 13 : Rechercher les véhicules d'une marque donnée ET dont le tarif est inférieur à 100 DT")
    @GetMapping("/rechercher/marque-tarif-inferieur")
    public List<VehiculeDTO> rechercherParMarqueEtTarifInferieurA(
            @RequestParam String marque,
            @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.rechercherParMarqueEtTarifInferieurA(marque, tarif);
    }

    @Operation(description = "Scénario 17 : Afficher les véhicules disponibles classés par tarif croissant")
    @GetMapping("/rechercher/disponibles-tarif-asc")
    public List<VehiculeDTO> rechercherDisponiblesTriesParTarifAsc() {
        return vehiculeService.rechercherDisponiblesTriesParTarifAsc();
    }

    @Operation(description = "Scénario 18 : Afficher les véhicules classés par tarif décroissant")
    @GetMapping("/rechercher/tarif-desc")
    public List<VehiculeDTO> rechercherTousTriesParTarifDesc() {
        return vehiculeService.rechercherTousTriesParTarifDesc();
    }

    // --- Atelier JPQL ---

    @Operation(description = "JPQL : Afficher les véhicules appartenant à une agence donnée")
    @GetMapping("/agence/{idAgence}")
    public List<VehiculeDTO> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @Operation(description = "JPQL : Compter le nombre de véhicules de chaque agence")
    @GetMapping("/statistiques/par-agence")
    public List<StatistiqueCountDTO> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
