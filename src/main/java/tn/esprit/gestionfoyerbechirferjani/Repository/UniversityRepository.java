package tn.esprit.gestionfoyerbechirferjani.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.gestionfoyerbechirferjani.Entity.Universite;

@Repository
public interface UniversityRepository extends JpaRepository<Universite, Long> {
    Universite findByNomUniversite(String nomUniversite);
}
