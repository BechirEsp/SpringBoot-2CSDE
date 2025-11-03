package tn.esprit.gestionfoyerbechirferjani.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionfoyerbechirferjani.Entity.Chambre;
import tn.esprit.gestionfoyerbechirferjani.Repository.ChambreRepository;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IChambreService;

import java.util.List;

@Service
@AllArgsConstructor
public class ChambreServiceImpl implements IChambreService {
    private final ChambreRepository chambreRepo;

    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepo.findAll();
    }

    @Override
    public Chambre addChambre(Chambre f) {
        return chambreRepo.save(f);
    }

    @Override
    public Chambre updateChambre(Chambre f) {
        return chambreRepo.save(f);
    }

    @Override
    public Chambre retrieveChambre(long idChambre) {
        return chambreRepo.findById(idChambre).orElse(null);
    }

    @Override
    public void removeChambre(long idChambre) {
        chambreRepo.deleteById(idChambre);
    }

    @Override
    public List<Chambre> fetchChambresByUniversityName(String nomUniversite) {
        return chambreRepo.findByBlocFoyerUniversiteNomUniversite(nomUniversite);
    }

}
