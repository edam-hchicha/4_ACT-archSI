package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Contrat;
import tn.esprit.autoloc.entities.Vehicule;

import java.util.List;

public interface vehiculeRepository extends JpaRepository<Vehicule,Long> {
    List<Vehicule> findByMarque(String marque);
    List<Vehicule>findByCategorie(String categorie);
    List<Vehicule>findByStatut(String Statut);
    List<Vehicule> findByMarqueContaining(String chaine);                                // 5
    List<Vehicule> findByModeleStartingWith(String chaine);                              // 6
    List<Vehicule> findByTarifJournalierGreaterThan(Long tarif);                   // 8
    List<Vehicule> findByTarifJournalierLessThan(Long tarif);                      // 9
    List<Vehicule> findByTarifJournalierGreaterThanEqual(Long tarif);              // 10
    List<Vehicule> findByMarqueAndStatut(String marque, String statut);          // 11
    List<Vehicule> findByCategorieOrCategorie(String c1, String c2); // 12
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, Long tarif); // 13
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(String statut);         // 17
    List<Vehicule> findAllByOrderByTarifJournalierDesc();


}







