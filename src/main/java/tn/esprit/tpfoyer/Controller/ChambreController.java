package tn.esprit.tpfoyer.Controller;

import tn.esprit.tpfoyer.Entity.Chambre;
import tn.esprit.tpfoyer.Entity.TypeChambre;
import tn.esprit.tpfoyer.Service.ChambreService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chambres")
@RequiredArgsConstructor
public class ChambreController {

    private final ChambreService chambreService;

    @PostMapping
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    @PutMapping
    public Chambre updateChambre(@RequestBody Chambre chambre) {
        return chambreService.updateChambre(chambre);
    }

    @GetMapping
    public List<Chambre> getAllChambres() {
        return chambreService.getAllChambres();
    }

    @GetMapping("/{id}")
    public Chambre getChambre(@PathVariable Long id) {
        return chambreService.getChambreById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteChambre(@PathVariable Long id) {
        chambreService.deleteChambre(id);
    }

    // 🔍 Recherche par numéro
    @GetMapping("/numero/{numero}")
    public List<Chambre> getByNumero(@PathVariable Long numero) {
        return chambreService.getByNumeroChambre(numero);
    }

    // 🔍 Recherche par numéro + type
    @GetMapping("/numero/{numero}/type/{type}")
    public List<Chambre> getByNumeroAndType(@PathVariable Long numero,
                                            @PathVariable TypeChambre type) {
        return chambreService.getByNumeroAndType(numero, type);
    }

    // 🗑 Supprimer par numéro
    @DeleteMapping("/numero/{numero}")
    public long deleteByNumero(@PathVariable Long numero) {
        return chambreService.deleteByNumero(numero);
    }
}