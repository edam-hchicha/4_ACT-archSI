package tn.esprit.autoloc.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.entities.Employe;
import tn.esprit.autoloc.repository.agenceRepository;
import tn.esprit.autoloc.repository.employeRepository;
import tn.esprit.autoloc.service.interfaces.IEmployeService;
import java.util.List;

@Service
public class EmployeServiceImpl implements IEmployeService {

    private final employeRepository employeRepo;
    private final agenceRepository agenceRepo;

    public EmployeServiceImpl(employeRepository employeRepo, agenceRepository agenceRepo) {
        this.employeRepo = employeRepo;
        this.agenceRepo = agenceRepo;
    }

    @Override
    public Employe addEmploye(Employe employe) { return employeRepo.save(employe); }

    @Override
    public List<Employe> retrieveAllEmployes() { return employeRepo.findAll(); }

    @Override
    public Employe retrieveEmploye(Long id) { return employeRepo.findById(id).orElse(null); }

    @Override
    public Employe updateEmploye(Employe employe) { return employeRepo.save(employe); }

    @Override
    public void removeEmploye(Long id) { employeRepo.deleteById(id); }

    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepo.findById(idEmploye)
                .orElseThrow(() -> new EntityNotFoundException("Employé introuvable : " + idEmploye));
        employe.setAgence(null);              // supprime le lien, pas les entités
        return employeRepo.save(employe);
    }

    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepo.findById(idEmploye)
                .orElseThrow(() -> new EntityNotFoundException("Employé introuvable : " + idEmploye));
        Agence agence = agenceRepo.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + idAgence));

        if (employe.getAgence() != null) {
            throw new IllegalStateException(
                    "Employé déjà affecté à l'agence " + employe.getAgence().getIdAgence()
                            + " : il faut d'abord le désaffecter.");
        }
        employe.setAgence(agence);
        return employeRepo.save(employe);
    }
}