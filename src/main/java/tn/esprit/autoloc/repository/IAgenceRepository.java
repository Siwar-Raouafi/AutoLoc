package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Repository
public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // Scénario 4 : agences situées dans une ville donnée
    List<Agence> findByVille(String ville);

    // Scénario 7 : agences dont le nom se termine par une chaîne
    List<Agence> findByNomEndingWith(String suffixe);
}
