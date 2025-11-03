package tn.esprit.gestionfoyerbechirferjani.Repository;

import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import tn.esprit.gestionfoyerbechirferjani.Entity.Chambre;

import java.util.List;


@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long>{
    List<Chambre> findByBlocFoyerUniversiteNomUniversite(String nom);

    List<Chambre> findAllByNumeroChambreIn(List<Long> chambres);
}
