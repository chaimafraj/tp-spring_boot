package tn.esprit.tpfoyer.Service;

import tn.esprit.tpfoyer.Entity.Foyer;

import java.util.List;

public interface FoyerService {

    Foyer addFoyer(Foyer foyer);

    Foyer updateFoyer(Foyer foyer);

    List<Foyer> getAllFoyers();

    Foyer getFoyerById(Long id);

    void deleteFoyer(Long id);


}
