package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface maintenanceRepository extends JpaRepository<Maintenance,Long> {
    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);
}

