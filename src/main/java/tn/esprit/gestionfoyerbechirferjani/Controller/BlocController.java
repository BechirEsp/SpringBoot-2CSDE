package tn.esprit.gestionfoyerbechirferjani.Controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionfoyerbechirferjani.Entity.Bloc;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IBlocService;

import java.util.List;

@RestController
@RequestMapping("bloc")
@AllArgsConstructor
@Tag(name = "Bloc", description = "APIs for managing blocs")
public class BlocController {
    private IBlocService IBlocService;

    @Operation(description = "récupérer toutes les blocs de la base de données")
    @GetMapping
    public List<Bloc> retrieveAllBlocs() {
        return IBlocService.retrieveAllBlocs();
    }

    @Operation(description = "ajouter un nouveau bloc")
    @PostMapping("/create")
    public Bloc addBloc(@RequestBody Bloc f) {
        return IBlocService.addBloc(f);
    }

    @Operation(description = "mettre à jour un bloc existant")
    @PutMapping("/update")
    public Bloc updateBloc(@RequestBody Bloc f) {
        return IBlocService.updateBloc(f);
    }

    @Operation(description = "récupérer un bloc par son identifiant")
    @GetMapping("{id}")
    public Bloc retrieveBloc(@PathVariable Long id) {
            return IBlocService.retrieveBloc(id);
    }

    @Operation(description = "supprimer un bloc par son identifiant")
    @DeleteMapping("delete/{id}")
    public void removeBloc(@PathVariable long id) {
        IBlocService.removeBloc(id);
    }

    @PostMapping("/affecterChambres")
    public Bloc affecterChambresABloc(@RequestParam Long blocId,@RequestBody List<Long> numChambres) {
        return IBlocService.affecterChambresABloc(numChambres,blocId);
    }
}
