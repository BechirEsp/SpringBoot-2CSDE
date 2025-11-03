package tn.esprit.gestionfoyerbechirferjani.Entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@Entity

public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String idReservation;
    private Date anneeUniversitaire;
    private Boolean estValide;

    @JsonIgnore
    @ManyToMany
    private List<Etudiant> etudiants;
}
