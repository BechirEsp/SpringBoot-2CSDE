package tn.esprit.gestionfoyerbechirferjani.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionfoyerbechirferjani.Entity.Reservation;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IReservationService;

import java.util.List;

@RestController
@RequestMapping("reservation")
@AllArgsConstructor
@Tag(name = "Reservation", description = "APIs for managing reservations")
public class ReservationController {
    private IReservationService IReservationService;

    @Operation(description = "récupérer toutes les reservations de la base de données")
    @GetMapping
    public List<Reservation> retrieveAllReservations() {
        return IReservationService.retrieveAllReservations();
    }

    @Operation(description = "ajouter une nouvelle reservation")
    @PostMapping("/create")
    public Reservation addReservation(@RequestBody Reservation f) {
        return IReservationService.addReservation(f);
    }

    @Operation(description = "mettre à jour une reservation existante")
    @PutMapping("/update")
    public Reservation updateReservation(@RequestBody Reservation f) {
        return IReservationService.updateReservation(f);
    }

    @Operation(description = "récupérer une reservation par son identifiant")
    @GetMapping("{id}")
    public Reservation retrieveReservation(@PathVariable String id) {
        return IReservationService.retrieveReservation(id);
    }

    @Operation(description = "supprimer une reservation par son identifiant")
    @DeleteMapping("delete/{id}")
    public void removeReservation(@PathVariable String id) {
        IReservationService.removeReservation(id);
    }
}
