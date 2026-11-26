package tn.esprit.autoloc.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.entities.Equipement;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.repository.agenceRepository;
import tn.esprit.autoloc.repository.equipementRepository;
import tn.esprit.autoloc.repository.vehiculeRepository;
import tn.esprit.autoloc.service.interfaces.IVehiculeService;
import java.util.HashSet;
import java.util.List;

@Service
public class VehiculeServiceImpl implements IVehiculeService {

    private final vehiculeRepository vehiculeRepo;
    private final agenceRepository agenceRepo;
    private final equipementRepository equipementRepo;

    public VehiculeServiceImpl(vehiculeRepository vehiculeRepo,
                               agenceRepository agenceRepo,
                               equipementRepository equipementRepo) {
        this.vehiculeRepo = vehiculeRepo;
        this.agenceRepo = agenceRepo;
        this.equipementRepo = equipementRepo;
    }

    @Override
    public Vehicule addVehicule(Vehicule vehicule) { return vehiculeRepo.save(vehicule); }

    @Override
    public List<Vehicule> retrieveAllVehicules() { return vehiculeRepo.findAll(); }

    @Override
    public Vehicule retrieveVehicule(Long id) { return vehiculeRepo.findById(id).orElse(null); }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) { return vehiculeRepo.save(vehicule); }

    @Override
    public void removeVehicule(Long id) { vehiculeRepo.deleteById(id); }

    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable : " + idVehicule));
        Agence agence = agenceRepo.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + idAgence));

        vehicule.setAgence(agence);
        return vehiculeRepo.save(vehicule);
    }


    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable : " + idVehicule));
        Equipement equipement = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Équipement introuvable : " + idEquipement));

        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new HashSet<>());
        }
        vehicule.getEquipements().add(equipement);
        return vehiculeRepo.save(vehicule);
    }


    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable : " + idVehicule));

        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements()
                    .removeIf(e -> e.getIdEquipement().equals(idEquipement));
        }
        return vehiculeRepo.save(vehicule);
    }
}