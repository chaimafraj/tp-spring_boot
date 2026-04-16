package tn.esprit.tpfoyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpfoyer.Entity.Bloc;
import tn.esprit.tpfoyer.Entity.Chambre;
import tn.esprit.tpfoyer.Entity.TypeChambre;

import java.util.List;

public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findByBloc(Bloc bloc);

    List<Chambre> findByNumeroChambre(Long numero);

    List<Chambre> findByNumeroChambreAndTypeC(Long numero, TypeChambre type);


    long deleteByNumeroChambre(Long numero);
}
