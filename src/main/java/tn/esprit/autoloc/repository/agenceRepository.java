package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Agence;

import java.util.List;


public interface agenceRepository extends JpaRepository<Agence,Long> {
    List<Agence> findByVille(String ville);                                              // 4
    List<Agence> findByNomEndingWith(String chaine);  }
