package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.EmployeDTO;

import java.util.List;

public interface IEmployeService {
    EmployeDTO ajouterEmploye(EmployeDTO employeDTO);

    EmployeDTO modifierEmploye(Long idEmploye, EmployeDTO employeDTO);

    EmployeDTO recupererEmploye(Long idEmploye);

    List<EmployeDTO> recupererTousLesEmployes();

    void supprimerEmploye(Long idEmploye);
}
