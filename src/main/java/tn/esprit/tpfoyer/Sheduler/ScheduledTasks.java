package tn.esprit.tpfoyer.Sheduler;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tpfoyer.Entity.*;
import tn.esprit.tpfoyer.repository.*;

import java.time.Year;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@RequiredArgsConstructor
@Component
public class ScheduledTasks {

    private final BlocRepository blocRepository;
    private final ChambreRepository chambreRepository;
    private final FoyerRepository foyerRepository;
    private final EtudiantRepository etudiantRepository;
    private final UniversiteRepository universiteRepository;
    private final ReservationRepository reservationRepository;

    private static final Logger logger = LoggerFactory.getLogger(ScheduledTasks.class);

    // ✅ Service 01 : toutes les minutes - Liste des chambres par bloc
    @Transactional
    @Scheduled(fixedRate = 60000)
    public void listeChambresParBloc() {
        List<Bloc> blocs = blocRepository.findAll();

        for (Bloc bloc : blocs) {
            logger.info("Bloc => {} ayant une capacité {}",
                    bloc.getNomBloc(), bloc.getCapaciteBloc());

            List<Chambre> chambres = chambreRepository.findByBloc(bloc);

            if (chambres == null || chambres.isEmpty()) {
                logger.info("Pas de chambre disponible dans ce bloc");
            } else {
                logger.info("La liste des chambres pour ce bloc:");
                for (Chambre chambre : chambres) {
                    logger.info("NumChambre: {} type: {}",
                            chambre.getNumeroChambre(), chambre.getTypeC());
                }
            }
            logger.info("********************");
        }
    }

    // ✅ Service 02 : toutes les minutes - Liste des blocs par foyer
    @Transactional
    @Scheduled(fixedRate = 60000)
    public void listeBlocsParFoyer() {
        List<Foyer> foyers = foyerRepository.findAll();

        for (Foyer foyer : foyers) {
            logger.info("Foyer => {} ayant une capacité {}",
                    foyer.getNomFoyer(), foyer.getCapaciteFoyer());

            List<Bloc> blocs = blocRepository.findByFoyer(foyer);

            if (blocs == null || blocs.isEmpty()) {
                logger.info("Pas de bloc disponible dans ce foyer");
            } else {
                logger.info("La liste des blocs pour ce foyer:");
                for (Bloc bloc : blocs) {
                    logger.info("NomBloc: {} capacité: {}",
                            bloc.getNomBloc(), bloc.getCapaciteBloc());
                }
            }
            logger.info("********************");
        }
    }

    // ✅ Service 03 : à minuit - Nombre de places disponibles par chambre
    @Transactional
    @Scheduled(cron = "0 0 0 * * *")
    public void nbPlacesDisponibleParChambreAnneeEnCours() {
        List<Chambre> chambres = chambreRepository.findAll();
        int anneeEnCours = Year.now().getValue();

        for (Chambre chambre : chambres) {

            List<Reservation> reservations = new ArrayList<>(chambre.getReservations());

            if (reservations.isEmpty()) {
                logger.info("La chambre {} {} n'a aucune réservation",
                        chambre.getTypeC(), chambre.getNumeroChambre());
                continue;
            }

            long nbReservations = reservations.stream()
                    .filter(r -> {
                        if (r.getAnneeUniversitaire() == null) return false;
                        Calendar cal = Calendar.getInstance();
                        cal.setTime(r.getAnneeUniversitaire());
                        return cal.get(Calendar.YEAR) == anneeEnCours;
                    })
                    .count();

            int capacite = chambre.getTypeC().getCapacite();
            long placesDisponibles = capacite - nbReservations;

            if (placesDisponibles <= 0) {
                logger.info("La chambre {} {} est complete",
                        chambre.getTypeC(), chambre.getNumeroChambre());
            } else {
                logger.info("Le nombre de place disponible pour la chambre {} {} est {}",
                        chambre.getTypeC(), chambre.getNumeroChambre(), placesDisponibles);
            }
        }
    }

    // ✅ Service 04 : à minuit - Liste des étudiants avec leurs réservations
    @Transactional
    @Scheduled(cron = "0 0 0 * * *")
    public void listeEtudiantsAvecReservations() {
        List<Etudiant> etudiants = etudiantRepository.findAll();

        for (Etudiant etudiant : etudiants) {
            logger.info("Etudiant => {} {} (CIN: {})",
                    etudiant.getNomEt(), etudiant.getPrenomEt(), etudiant.getCin());

            List<Reservation> reservations = new ArrayList<>(etudiant.getReservations());

            if (reservations.isEmpty()) {
                logger.info("Pas de réservation pour cet étudiant");
            } else {
                logger.info("Nombre de réservations: {}", reservations.size());
                for (Reservation reservation : reservations) {
                    logger.info("Réservation ID: {} - Valide: {} - Année: {}",
                            reservation.getIdReservation(),
                            reservation.isEstValide(),
                            reservation.getAnneeUniversitaire());
                }
            }
            logger.info("********************");
        }
    }

    // ✅ Service 05 : toutes les minutes - Liste des universités avec leur foyer
    @Transactional
    @Scheduled(fixedRate = 60000)
    public void listeUniversitesAvecFoyer() {
        List<Universite> universites = universiteRepository.findAll();

        for (Universite universite : universites) {
            logger.info("Université => {} - Adresse: {}",
                    universite.getNomUniversite(), universite.getAdresse());

            Foyer foyer = universite.getFoyer();

            if (foyer == null) {
                logger.info("Pas de foyer associé à cette université");
            } else {
                logger.info("Foyer associé: {} - Capacité: {}",
                        foyer.getNomFoyer(), foyer.getCapaciteFoyer());
            }
            logger.info("********************");
        }
    }
}