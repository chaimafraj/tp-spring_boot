package tn.esprit.tpfoyer.Controller;

import tn.esprit.tpfoyer.Entity.Foyer;
import tn.esprit.tpfoyer.Service.FoyerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foyers")
@RequiredArgsConstructor
public class FoyerController {

    private final FoyerService foyerService;

    // Ajouter foyer
    @PostMapping
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    // Modifier foyer
    @PutMapping
    public Foyer updateFoyer(@RequestBody Foyer foyer) {
        return foyerService.updateFoyer(foyer);
    }

    // Afficher tous
    @GetMapping
    public List<Foyer> getAllFoyers() {
        return foyerService.getAllFoyers();
    }

    // Afficher par id
    @GetMapping("/{id}")
    public Foyer getFoyer(@PathVariable Long id) {
        return foyerService.getFoyerById(id);
    }

    // Supprimer
    @DeleteMapping("/{id}")
    public void deleteFoyer(@PathVariable Long id) {
        foyerService.deleteFoyer(id);
    }


}