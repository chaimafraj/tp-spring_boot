package tn.esprit.tpfoyer.Service;

import tn.esprit.tpfoyer.Entity.Bloc;
import java.util.List;

public interface BlocService {

    Bloc addBloc(Bloc bloc);

    Bloc updateBloc(Bloc bloc);

    List<Bloc> getAllBlocs();

    Bloc getBlocById(Long id);

    void deleteBloc(Long id);

}