package tn.esprit.gestionfoyerbechirferjani.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionfoyerbechirferjani.Entity.Reservation;
import tn.esprit.gestionfoyerbechirferjani.Repository.ReservationRepository;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IReservationService;

import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {
    private final ReservationRepository reservationRepo;

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepo.findAll();
    }

    @Override
    public Reservation addReservation(Reservation f) {
        return reservationRepo.save(f);
    }

    @Override
    public Reservation updateReservation(Reservation f) {
        return reservationRepo.save(f);
    }

    @Override
    public Reservation retrieveReservation(String idReservation) {
        return reservationRepo.findById(idReservation).orElse(null);
    }

    @Override
    public void removeReservation(String idReservation) {
        reservationRepo.deleteById(idReservation);
    }
}
