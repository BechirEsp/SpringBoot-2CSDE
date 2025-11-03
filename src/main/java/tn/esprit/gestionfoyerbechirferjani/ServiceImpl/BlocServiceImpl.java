package tn.esprit.gestionfoyerbechirferjani.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionfoyerbechirferjani.Entity.Bloc;
import tn.esprit.gestionfoyerbechirferjani.Entity.Chambre;
import tn.esprit.gestionfoyerbechirferjani.Repository.BlocRepository;
import tn.esprit.gestionfoyerbechirferjani.Repository.ChambreRepository;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IBlocService;

import java.util.List;

@Service
@AllArgsConstructor
public class BlocServiceImpl implements IBlocService {
    private final BlocRepository blocRepo;
    private final ChambreRepository chambreRepo;

    @Override
    public List<Bloc> retrieveAllBlocs() {
        return blocRepo.findAll();
    }

    @Override
    public Bloc addBloc(Bloc f) {
        return blocRepo.save(f);
    }

    @Override
    public Bloc updateBloc(Bloc f) {
        return blocRepo.save(f);
    }

    @Override
    public Bloc retrieveBloc(long idBloc) {
        return blocRepo.findById(idBloc).orElse(null);
    }

    @Override
    public void removeBloc(long idBloc) {
        blocRepo.deleteById(idBloc);
    }

    @Override
    public Bloc affecterChambresABloc(List<Long> numChambres, long idBloc) {
        Bloc bloc = retrieveBloc(idBloc);
        if (bloc != null) {
            List<Chambre> chambres = chambreRepo.findAllByNumeroChambreIn(numChambres);
            for (Chambre c : chambres) {
               c.setBloc(bloc);
               chambreRepo.save(c);
            }
        }
        return bloc;
    }
}
