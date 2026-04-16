package tn.esprit.tpfoyer.Service;
import tn.esprit.tpfoyer.Entity.Chambre;
import tn.esprit.tpfoyer.Entity.TypeChambre;

import java.util.List;

public interface ChambreService {

    Chambre addChambre(Chambre chambre);

    Chambre updateChambre(Chambre chambre);

    List<Chambre> getAllChambres();

    Chambre getChambreById(Long id);

    void deleteChambre(Long id);

    // Méthodes personnalisées
    List<Chambre> getByNumeroChambre(Long numero);

    List<Chambre> getByNumeroAndType(Long numero, TypeChambre type);

    long deleteByNumero(Long numero);
}