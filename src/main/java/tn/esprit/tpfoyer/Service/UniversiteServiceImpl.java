package tn.esprit.tpfoyer.Service;


import tn.esprit.tpfoyer.Entity.Universite;
import tn.esprit.tpfoyer.repository.UniversiteRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UniversiteServiceImpl implements UniversiteService {

    private final UniversiteRepository universiteRepository;

    @Override
    public Universite addUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public Universite updateUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public List<Universite> getAllUniversites() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite getUniversiteById(Long id) {
        return universiteRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteUniversite(Long id) {
        universiteRepository.deleteById(id);
    }

    @Override
    public List<Universite> getByNom(String nom) {
        return universiteRepository.findByNomUniversite(nom);
    }

    @Override
    public List<Universite> getByNomAndAdresse(String nom, String adresse) {
        return universiteRepository.findByNomUniversiteAndAdresse(nom, adresse);
    }

    @Override
    public long deleteByAdresse(String adresse) {
        return universiteRepository.deleteByAdresse(adresse);
    }
}