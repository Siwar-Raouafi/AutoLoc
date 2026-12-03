package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;

import java.util.List;

public interface IEmployeService {
    EmployeDTO ajouterEmploye(Employe employe);

    EmployeDTO modifierEmploye(Long idEmploye, Employe employe);

    EmployeDTO recupererEmploye(Long idEmploye);

    List<EmployeDTO> recupererTousLesEmployes();

    void supprimerEmploye(Long idEmploye);
}
