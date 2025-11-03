package tn.esprit.gestionfoyerbechirferjani.ServiceInterface;

import tn.esprit.gestionfoyerbechirferjani.Entity.Reservation;

import java.util.List;

public interface IReservationService {
    List<Reservation> retrieveAllReservations();
    Reservation addReservation (Reservation f);
    Reservation updateReservation (Reservation f);
    Reservation retrieveReservation (String idReservation);
    void removeReservation (String idReservation);
}
