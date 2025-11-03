package tn.esprit.gestionfoyerbechirferjani.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.gestionfoyerbechirferjani.Entity.Foyer;
import tn.esprit.gestionfoyerbechirferjani.Entity.TypeChambre;

import java.util.List;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> {
    List<Foyer> findByBlocsChambresTypeCAndBlocsChambresReservationsEtudiantsNomEt(TypeChambre type, String nomEt);
}
