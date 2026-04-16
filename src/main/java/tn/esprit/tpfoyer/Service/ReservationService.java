package tn.esprit.tpfoyer.Service;


import tn.esprit.tpfoyer.Entity.Reservation;

import java.util.List;

public interface ReservationService {

    Reservation addReservation(Reservation reservation);

    Reservation updateReservation(Reservation reservation);

    List<Reservation> getAllReservations();

    Reservation getReservationById(Integer id);

    void deleteReservation(Integer id);


}
