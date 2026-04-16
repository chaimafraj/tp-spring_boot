package tn.esprit.tpfoyer.repository;


import tn.esprit.tpfoyer.Entity.Universite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UniversiteRepository extends JpaRepository<Universite, Long> {

    List<Universite> findByNomUniversite(String nomUniversite);

    List<Universite> findByNomUniversiteAndAdresse(String nomUniversite, String adresse);

    long deleteByAdresse(String adresse);
}
