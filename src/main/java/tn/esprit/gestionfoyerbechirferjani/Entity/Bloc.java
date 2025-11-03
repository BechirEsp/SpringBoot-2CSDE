package tn.esprit.gestionfoyerbechirferjani.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Bloc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBloc;
    private String nomBloc;
    private Long capaciteBloc;

    @JsonIgnore
    @ManyToOne
    private Foyer foyer;
    @JsonIgnore
    @OneToMany(mappedBy = "bloc")
    private List<Chambre> chambres;


}
