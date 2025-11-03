package tn.esprit.gestionfoyerbechirferjani.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionfoyerbechirferjani.Entity.Etudiant;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IEtudiantService;

import java.util.List;

@RestController
@RequestMapping("etudiant")
@AllArgsConstructor
@Tag(name = "Etudiant", description = "APIs for managing etudiants")
public class EtudiantController {
    private IEtudiantService IEtudiantService;

    @Operation(description = "récupérer tous les étudiants de la base de données")
    @GetMapping
    public List<Etudiant> retrieveAllEtudiants() {
        return IEtudiantService.retrieveAllEtudiants();
    }

    @Operation(description = "ajouter un nouvel étudiant")
    @PostMapping("/create")
    public Etudiant addEtudiant(@RequestBody Etudiant f) {
        return IEtudiantService.addEtudiant(f);
    }

    @Operation(description = "mettre à jour un étudiant existant")
    @PutMapping("/update")
    public Etudiant updateEtudiant(@RequestBody Etudiant f) {
        return IEtudiantService.updateEtudiant(f);
    }

    @Operation(description = "récupérer un étudiant par son identifiant")
    @GetMapping("{id}")
    public Etudiant retrieveEtudiant(@PathVariable Long id) {
        return IEtudiantService.retrieveEtudiant(id);
    }

    @Operation(description = "supprimer un étudiant par son identifiant")
    @DeleteMapping("delete/{id}")
    public void removeEtudiant(@PathVariable long id) {
        IEtudiantService.removeEtudiant(id);
    }
}
