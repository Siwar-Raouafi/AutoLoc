package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.mapper.EmployeMapper;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    @Override
    @Transactional
    public EmployeDTO ajouterEmploye(EmployeDTO employeDTO) {
        Employe employe = employeMapper.toEntity(employeDTO);
        employe.setIdEmploye(null);
        if (employeDTO.getIdAgence() != null) {
            Agence agence = agenceRepository.findById(employeDTO.getIdAgence())
                    .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + employeDTO.getIdAgence()));
            employe.setAgence(agence);
        }
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    @Transactional
    public EmployeDTO modifierEmploye(Long idEmploye, EmployeDTO employeDTO) {
        Employe existant = findEmployeEntity(idEmploye);
        existant.setNom(employeDTO.getNom());
        existant.setPrenom(employeDTO.getPrenom());
        existant.setRole(employeDTO.getRole());
        if (employeDTO.getIdAgence() != null) {
            Agence agence = agenceRepository.findById(employeDTO.getIdAgence())
                    .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + employeDTO.getIdAgence()));
            existant.setAgence(agence);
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
