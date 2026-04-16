package tn.esprit.tpfoyer.Service;

import tn.esprit.tpfoyer.Entity.Etudiant;

import java.util.List;

public interface EtudiantService {

    Etudiant addEtudiant(Etudiant etudiant);

    Etudiant updateEtudiant(Etudiant etudiant);

    List<Etudiant> getAllEtudiants();

    Etudiant getEtudiantById(Long id);

    void deleteEtudiant(Long id);

    // Méthodes personnalisées
    List<Etudiant> getByEcole(String ecole);

    List<Etudiant> getByNomAndPrenom(String nom, String prenom);

    long deleteByCin(Long cin);
}