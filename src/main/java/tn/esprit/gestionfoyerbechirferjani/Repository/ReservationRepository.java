package tn.esprit.gestionfoyerbechirferjani.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.gestionfoyerbechirferjani.Entity.Reservation;


@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
}
