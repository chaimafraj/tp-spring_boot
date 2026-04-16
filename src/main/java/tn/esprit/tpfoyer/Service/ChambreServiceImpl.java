package tn.esprit.tpfoyer.Service;

import tn.esprit.tpfoyer.Entity.Chambre;
import tn.esprit.tpfoyer.Entity.TypeChambre;
import tn.esprit.tpfoyer.repository.ChambreRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChambreServiceImpl implements ChambreService {

    private final ChambreRepository chambreRepository;

    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> getAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre getChambreById(Long id) {
        return chambreRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteChambre(Long id) {
        chambreRepository.deleteById(id);
    }

    @Override
    public List<Chambre> getByNumeroChambre(Long numero) {
        return chambreRepository.findByNumeroChambre(numero);
    }

    @Override
    public List<Chambre> getByNumeroAndType(Long numero, TypeChambre type) {
        return chambreRepository.findByNumeroChambreAndTypeC(numero, type);
    }

    @Override
    public long deleteByNumero(Long numero) {
        return chambreRepository.deleteByNumeroChambre(numero);
    }
}