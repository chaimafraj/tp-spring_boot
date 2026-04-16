package tn.esprit.tpfoyer.repository;

import tn.esprit.tpfoyer.Entity.Bloc;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpfoyer.Entity.Foyer;

import java.util.List;

public interface BlocRepository extends JpaRepository<Bloc, Long> {

    List<Bloc> findByNomBloc(String nomBloc);

    List<Bloc> findByNomBlocAndCapaciteBloc(String nomBloc, Long capaciteBloc);
    List<Bloc> findByFoyer(Foyer foyer);

    long deleteByNomBloc(String nomBloc);
}
