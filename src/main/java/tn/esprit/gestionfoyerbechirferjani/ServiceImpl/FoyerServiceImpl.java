package tn.esprit.gestionfoyerbechirferjani.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionfoyerbechirferjani.Entity.Bloc;
import tn.esprit.gestionfoyerbechirferjani.Entity.Foyer;
import tn.esprit.gestionfoyerbechirferjani.Entity.TypeChambre;
import tn.esprit.gestionfoyerbechirferjani.Entity.Universite;
import tn.esprit.gestionfoyerbechirferjani.Repository.BlocRepository;
import tn.esprit.gestionfoyerbechirferjani.Repository.FoyerRepository;
import tn.esprit.gestionfoyerbechirferjani.Repository.UniversityRepository;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IFoyerService;

import java.util.List;

@Service
@AllArgsConstructor
public class FoyerServiceImpl implements IFoyerService {
    private final FoyerRepository foyerRepo;
    private final UniversityRepository uniRepo;
    private final BlocRepository blocRepo;

    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepo.findAll();
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepo.save(f);
    }

    @Override
    public Foyer updateFoyer(Foyer f) {
        return foyerRepo.save(f);
    }

    @Override
    public Foyer retrieveFoyer(long idFoyer) {
        return foyerRepo.findById(idFoyer).orElse(null);
    }

    @Override
    public void removeFoyer(long idFoyer) {
        foyerRepo.deleteById(idFoyer);
    }

    @Override
    public List<Foyer> getbyTypeChambreAndNomEtudiant(TypeChambre type, String nomEt) {
        return foyerRepo.findByBlocsChambresTypeCAndBlocsChambresReservationsEtudiantsNomEt(type, nomEt);
    }

    @Override
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) {
        Universite universite = uniRepo.findById(idUniversite).orElse(null);
        if (universite != null) {
            foyer.setUniversite(universite);
            if (foyer.getBlocs() != null) {
                foyer.getBlocs().forEach(b -> b.setFoyer(foyer));
            }
            foyerRepo.save(foyer);
        }
        return foyer;
    }


}
