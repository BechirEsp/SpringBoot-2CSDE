package tn.esprit.gestionfoyerbechirferjani.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.gestionfoyerbechirferjani.Entity.Bloc;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long>{
}
