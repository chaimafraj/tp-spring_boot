package tn.esprit.tpfoyer.repository;

import tn.esprit.tpfoyer.Entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    List<Reservation> findByEstValide(boolean estValide);

    List<Reservation> findByEstValideAndAnneeUniversitaire(boolean estValide, Date anneeUniversitaire);

    long deleteByEstValide(boolean estValide);
}
