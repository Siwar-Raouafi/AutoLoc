package tn.esprit.autoloc.service.tarification;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class TarificationService {

    private static final Map<String, String> BEAN_NAMES = Map.of(
            "STANDARD", "standard",
            "WEEKEND", "weekend",
            "LONGUE_DUREE", "longueDuree",
            "ENTREPRISE", "entreprise"
    );

    private final Map<String, StrategieTarification> strategies;

    public double calculerTarif(String typeTarif, double tarifJournalier, int jours) {
        if (tarifJournalier <= 0) {
            throw new IllegalArgumentException("Le tarif journalier doit être positif");
        }
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être positif");
        }
        if (typeTarif == null || typeTarif.isBlank()) {
            throw new IllegalArgumentException("Le type de tarif est obligatoire");
        }

        String beanName = BEAN_NAMES.get(typeTarif.trim().toUpperCase());
        StrategieTarification strategie = beanName != null ? strategies.get(beanName) : null;
        if (strategie == null) {
            throw new IllegalArgumentException("Type de tarif inconnu : " + typeTarif);
        }
        return strategie.calculer(tarifJournalier, jours);
    }
}
