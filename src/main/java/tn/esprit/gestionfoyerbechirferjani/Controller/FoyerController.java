package tn.esprit.gestionfoyerbechirferjani.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionfoyerbechirferjani.Entity.Foyer;
import tn.esprit.gestionfoyerbechirferjani.Entity.TypeChambre;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IFoyerService;

import java.util.List;

@RestController
@RequestMapping("foyer")
@AllArgsConstructor
@Tag(name = "Foyer", description = "APIs for managing foyers")
public class FoyerController {
    private IFoyerService IFoyerService;

    @Operation(description = "récupérer tous les foyers de la base de données")
    @GetMapping
    public List<Foyer> retrieveAllFoyers() {
        return IFoyerService.retrieveAllFoyers();
    }

    @Operation(description = "ajouter un nouveau foyer")
    @PostMapping("/create")
    public Foyer addFoyer(@RequestBody Foyer f) {
        return IFoyerService.addFoyer(f);
    }

    @Operation(description = "mettre à jour un foyer existant")
    @PutMapping("/update")
    public Foyer updateFoyer(@RequestBody Foyer f) {
        return IFoyerService.updateFoyer(f);
    }

    @Operation(description = "récupérer un foyer par son identifiant")
    @GetMapping("{id}")
    public Foyer retrieveFoyer(@PathVariable Long id) {
        return IFoyerService.retrieveFoyer(id);
    }

    @Operation(description = "supprimer un foyer par son identifiant")
    @DeleteMapping("delete/{id}")
    public void removeFoyer(@PathVariable long id) {
        IFoyerService.removeFoyer(id);
    }

    @GetMapping("/typeChambre/{type}/nomEtudiant/{nomEt}" )
    public List<Foyer> getFoyerByTypeChambreAndNomEtudiant(@PathVariable TypeChambre type,
                                                    @PathVariable String nomEt) {
        return IFoyerService.getbyTypeChambreAndNomEtudiant(type, nomEt);
    }
    @PostMapping("/ajouterEtAffecter/{idUni}")
    public Foyer ajouterEtAffecter(@RequestBody Foyer f, @PathVariable Long idUni) {
        return IFoyerService.ajouterFoyerEtAffecterAUniversite(f, idUni);
    }
}
