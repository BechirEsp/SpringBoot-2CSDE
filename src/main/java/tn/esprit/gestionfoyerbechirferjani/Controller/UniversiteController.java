package tn.esprit.gestionfoyerbechirferjani.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionfoyerbechirferjani.Entity.Universite;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IUniversiteService;

import java.util.List;

@RestController
@RequestMapping("universite")
@AllArgsConstructor
@Tag(name = "Universite", description = "APIs for managing universites")
public class UniversiteController {
    private IUniversiteService IUniversiteService;

    @Operation(description = "récupérer toutes les universités de la base de données")
    @GetMapping
    public List<Universite> retrieveAllUniversites() {
        return IUniversiteService.retrieveAllUniversites();
    }

    @Operation(description = "ajouter une nouvelle université")
    @PostMapping("/create")
    public Universite addUniversite(@RequestBody Universite f) {
        return IUniversiteService.addUniversite(f);
    }

    @Operation(description = "mettre à jour une université existante")
    @PutMapping("/update")
    public Universite updateUniversite(@RequestBody Universite f) {
        return IUniversiteService.updateUniversite(f);
    }

    @Operation(description = "récupérer une université par son identifiant")
    @GetMapping("{id}")
    public Universite retrieveUniversite(@PathVariable Long id) {
        return IUniversiteService.retrieveUniversite(id);
    }

    @Operation(description = "supprimer une université par son identifiant")
    @DeleteMapping("delete/{id}")
    public void removeUniversite(@PathVariable long id) {
        IUniversiteService.removeUniversite(id);
    }

    @PutMapping("/affecterFoyer/{foyer}/{universite}")
    public Universite affecterFoyerAUniversite(@PathVariable long foyer, @PathVariable String universite) {
        try {
            return IUniversiteService.affecterFoyerAUniversite(foyer, universite);
        } catch (RuntimeException e) {
            throw new RuntimeException("Error affecting foyer to universite: " + e.getMessage());
        }
    }

    @PutMapping("/desaffecterFoyer/{id}")
    public Universite desaffecterFoyerAUniversite(@PathVariable long id) {
        return IUniversiteService.desaffecterFoyerAUniversite(id);
    }
}