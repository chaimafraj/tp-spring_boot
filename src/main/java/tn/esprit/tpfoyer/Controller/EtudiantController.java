package tn.esprit.tpfoyer.Controller;
import tn.esprit.tpfoyer.Entity.Etudiant;
import tn.esprit.tpfoyer.Service.EtudiantService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
@RequiredArgsConstructor
public class EtudiantController {

    private final EtudiantService etudiantService;

    @PostMapping
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.addEtudiant(etudiant);
    }

    @PutMapping
    public Etudiant updateEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(etudiant);
    }

    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.getAllEtudiants();
    }

    @GetMapping("/{id}")
    public Etudiant getEtudiant(@PathVariable Long id) {
        return etudiantService.getEtudiantById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteEtudiant(@PathVariable Long id) {
        etudiantService.deleteEtudiant(id);
    }

    //  Recherche par école
    @GetMapping("/ecole/{ecole}")
    public List<Etudiant> getByEcole(@PathVariable String ecole) {
        return etudiantService.getByEcole(ecole);
    }

    // Recherche par nom + prénom
    @GetMapping("/nom/{nom}/prenom/{prenom}")
    public List<Etudiant> getByNomAndPrenom(@PathVariable String nom,
                                            @PathVariable String prenom) {
        return etudiantService.getByNomAndPrenom(nom, prenom);
    }

    //  Supprimer par CIN
    @DeleteMapping("/cin/{cin}")
    public long deleteByCin(@PathVariable Long cin) {
        return etudiantService.deleteByCin(cin);
    }
}