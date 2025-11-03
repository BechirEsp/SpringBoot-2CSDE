package tn.esprit.gestionfoyerbechirferjani.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionfoyerbechirferjani.Entity.Chambre;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IChambreService;

import java.util.List;

@RestController
@RequestMapping("chambre")
@AllArgsConstructor
@Tag(name = "Chambre", description = "APIs for managing chambres")
public class ChambreController {
    private IChambreService IChambreService;

    @Operation(description = "récupérer toutes les chambres de la base de données")
    @GetMapping
    public List<Chambre> retrieveAllChambres() {
        return IChambreService.retrieveAllChambres();
    }

    @Operation(description = "ajouter une nouvelle chambre")
    @PostMapping("/create")
    public Chambre addChambre(@RequestBody Chambre f) {
        return IChambreService.addChambre(f);
    }

    @Operation(description = "mettre à jour une chambre existante")
    @PutMapping("/update")
    public Chambre updateChambre(@RequestBody Chambre f) {
        return IChambreService.updateChambre(f);
    }

    @Operation(description = "récupérer une chambre par son identifiant")
    @GetMapping("{id}")
    public Chambre retrieveChambre(@PathVariable Long id) {
        return IChambreService.retrieveChambre(id);
    }

    @Operation(description = "supprimer une chambre par son identifiant")
    @DeleteMapping("delete/{id}")
    public void removeChambre(@PathVariable long id) {
        IChambreService.removeChambre(id);
    }

    @Operation(description = "récupérer les chambres par le nom de l'université")
    @GetMapping("/university/{nomUniversite}")
    public List<Chambre> fetchChambresByUniversityName(@PathVariable String nomUniversite) {
        return IChambreService.fetchChambresByUniversityName(nomUniversite);
    }
}
