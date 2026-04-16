package tn.esprit.tpfoyer.Service;
import tn.esprit.tpfoyer.Entity.Universite;

import java.util.List;

public interface UniversiteService {

    Universite addUniversite(Universite universite);

    Universite updateUniversite(Universite universite);

    List<Universite> getAllUniversites();

    Universite getUniversiteById(Long id);

    void deleteUniversite(Long id);

    // Méthodes personnalisées
    List<Universite> getByNom(String nom);

    List<Universite> getByNomAndAdresse(String nom, String adresse);

    long deleteByAdresse(String adresse);
}