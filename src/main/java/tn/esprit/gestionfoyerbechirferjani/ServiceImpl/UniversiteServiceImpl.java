package tn.esprit.gestionfoyerbechirferjani.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionfoyerbechirferjani.Entity.Foyer;
import tn.esprit.gestionfoyerbechirferjani.Entity.Universite;
import tn.esprit.gestionfoyerbechirferjani.Repository.FoyerRepository;
import tn.esprit.gestionfoyerbechirferjani.Repository.UniversityRepository;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IUniversiteService;

import java.util.List;

@Service
@AllArgsConstructor
public class UniversiteServiceImpl implements IUniversiteService {
    private final UniversityRepository univRepo;
    private final FoyerRepository foyerRepo;

    @Override
    public List<Universite> retrieveAllUniversites() {
        return univRepo.findAll();
    }

    @Override
    public Universite addUniversite(Universite f) {
        return univRepo.save(f);
    }

    @Override
    public Universite updateUniversite(Universite f) {
        return univRepo.save(f);
    }

    @Override
    public Universite retrieveUniversite(long idUniversite) {
        return univRepo.findById(idUniversite).orElse(null);
    }

    @Override
    public void removeUniversite(long idUniversite) {
        univRepo.deleteById(idUniversite);
    }

    @Override
    public Universite affecterFoyerAUniversite(long idFoyer, String nomUniversite) throws RuntimeException {
        Foyer foyer = foyerRepo.findById(idFoyer).orElse(null);
        if (foyer == null) {
            throw new RuntimeException("Foyer not found");
        }
        Universite uni = univRepo.findByNomUniversite(nomUniversite);
        if (uni == null) {
            throw new RuntimeException("Universite not found");
        }
        uni.setFoyer(foyer);
        return univRepo.save(uni);
    }

    @Override
    public Universite desaffecterFoyerAUniversite(long idUniversite) {
        Universite uni = univRepo.findById(idUniversite).orElse(null);
        if (uni == null) {
            throw new RuntimeException("Universite not found");
        }
        uni.setFoyer(null);
        return univRepo.save(uni);
    }
}
