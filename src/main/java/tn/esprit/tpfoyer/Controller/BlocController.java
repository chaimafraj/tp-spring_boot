package tn.esprit.tpfoyer.Controller;

import tn.esprit.tpfoyer.Entity.Bloc;
import tn.esprit.tpfoyer.Service.BlocService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Gestion Bloc")          // ← AJOUTER
@RestController
@RequestMapping("/blocs")
@RequiredArgsConstructor
public class BlocController {

    private final BlocService blocService;

    @Operation(description = "Ajouter un bloc")    // ← AJOUTER
    @PostMapping
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.addBloc(bloc);
    }

    @Operation(description = "Modifier un bloc")   // ← AJOUTER
    @PutMapping
    public Bloc updateBloc(@RequestBody Bloc bloc) {
        return blocService.updateBloc(bloc);
    }

    @Operation(description = "Récupérer tous les blocs")  // ← AJOUTER
    @GetMapping
    public List<Bloc> getAllBlocs() {
        return blocService.getAllBlocs();
    }

    @Operation(description = "Récupérer un bloc par ID")  // ← AJOUTER
    @GetMapping("/{id}")
    public Bloc getBloc(@PathVariable Long id) {
        return blocService.getBlocById(id);
    }

    @Operation(description = "Supprimer un bloc")  // ← AJOUTER
    @DeleteMapping("/{id}")
    public void deleteBloc(@PathVariable Long id) {
        blocService.deleteBloc(id);
    }
}