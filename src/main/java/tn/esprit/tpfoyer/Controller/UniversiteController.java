package tn.esprit.tpfoyer.Controller;
import tn.esprit.tpfoyer.Entity.Universite;
import tn.esprit.tpfoyer.Service.UniversiteService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/universites")
@RequiredArgsConstructor
public class UniversiteController {

    private final UniversiteService universiteService;

    @PostMapping
    public Universite addUniversite(@RequestBody Universite universite) {
        return universiteService.addUniversite(universite);
    }

    @PutMapping
    public Universite updateUniversite(@RequestBody Universite universite) {
        return universiteService.updateUniversite(universite);
    }

    @GetMapping
    public List<Universite> getAllUniversites() {
        return universiteService.getAllUniversites();
    }

    @GetMapping("/{id}")
    public Universite getUniversite(@PathVariable Long id) {
        return universiteService.getUniversiteById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteUniversite(@PathVariable Long id) {
        universiteService.deleteUniversite(id);
    }

    //  Recherche par nom
    @GetMapping("/nom/{nom}")
    public List<Universite> getByNom(@PathVariable String nom) {
        return universiteService.getByNom(nom);
    }

    //  Recherche par nom + adresse
    @GetMapping("/nom/{nom}/adresse/{adresse}")
    public List<Universite> getByNomAndAdresse(@PathVariable String nom,
                                               @PathVariable String adresse) {
        return universiteService.getByNomAndAdresse(nom, adresse);
    }

    // Supprimer par adresse
    @DeleteMapping("/adresse/{adresse}")
    public long deleteByAdresse(@PathVariable String adresse) {
        return universiteService.deleteByAdresse(adresse);
    }
}