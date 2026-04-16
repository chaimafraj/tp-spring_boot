package tn.esprit.tpfoyer.repository;

import tn.esprit.tpfoyer.Entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    List<Etudiant> findByEcole(String ecole);

    List<Etudiant> findByNomEtAndPrenomEt(String nomEt, String prenomEt);

    long deleteByCin(Long cin);
}
