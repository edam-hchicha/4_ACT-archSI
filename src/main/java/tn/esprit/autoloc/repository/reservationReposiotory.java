package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Paiement;
import tn.esprit.autoloc.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface reservationReposiotory extends JpaRepository<Reservation,Long> {
    List<Reservation> findByDateDebutAfter(LocalDate date);                              // 14
    List<Reservation> findByDateFinBefore(LocalDate date);
}
