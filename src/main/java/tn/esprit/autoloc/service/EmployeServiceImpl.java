package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.mapper.EmployeMapper;
import tn.esprit.autoloc.repository.IEmployeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final IEmployeRepository employeRepository;
    private final EmployeMapper employeMapper;

    @Override
    @Transactional
    public EmployeDTO ajouterEmploye(Employe employe) {
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    @Transactional
    public EmployeDTO modifierEmploye(Long idEmploye, Employe employe) {
        Employe existant = findEmployeEntity(idEmploye);
        existant.setNom(employe.getNom());
        existant.setPrenom(employe.getPrenom());
        existant.setRole(employe.getRole());
        if (employe.getAgence() != null) {
            existant.setAgence(employe.getAgence());
        }
        return employeMapper.toDto(employeRepository.save(existant));
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeDTO recupererEmploye(Long idEmploye) {
        return employeMapper.toDto(findEmployeEntity(idEmploye));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeDTO> recupererTousLesEmployes() {
        return employeMapper.toDtoList(employeRepository.findAll());
    }

    @Override
    @Transactional
    public void supprimerEmploye(Long idEmploye) {
        findEmployeEntity(idEmploye);
        employeRepository.deleteById(idEmploye);
    }

    private Employe findEmployeEntity(Long idEmploye) {
        return employeRepository.findById(idEmploye)
                .orElseThrow(() -> new EntityNotFoundException("Employe introuvable : " + idEmploye));
    }
}
