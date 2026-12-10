package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Scénario 1 : marque précise
    List<Vehicule> findByMarque(String marque);

    // Scénario 2 : catégorie donnée
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Scénario 3 : statut donné (DISPONIBLE)
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Scénario 5 : marque contenant une chaîne
    List<Vehicule> findByMarqueContaining(String marque);

    // Scénario 6 : modèle commençant par une chaîne
    List<Vehicule> findByModeleStartingWith(String modele);

    // Scénario 8 : tarif > 100 DT
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 9 : tarif < 50 DT
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // Scénario 10 : tarif >= 80 DT
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // Scénario 11 : marque donnée ET statut DISPONIBLE
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 12 : catégorie SUV OU BERLINE
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);

    // Scénario 13 : marque donnée ET tarif < 100 DT
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // Scénario 17 : véhicules disponibles triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // Scénario 18 : tous les véhicules triés par tarif décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // --- Atelier JPQL ---

    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
