package tn.esprit.gestionfoyerbechirferjani.ServiceImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionfoyerbechirferjani.Entity.Etudiant;
import tn.esprit.gestionfoyerbechirferjani.Repository.EtudiantRepository;
import tn.esprit.gestionfoyerbechirferjani.ServiceInterface.IEtudiantService;

import java.util.List;

@Service
@AllArgsConstructor
public class EtudiantServiceImpl implements IEtudiantService {
    private final EtudiantRepository etudiantRepo;

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepo.findAll();
    }

    @Override
    public Etudiant addEtudiant(Etudiant f) {
        return etudiantRepo.save(f);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant f) {
        return etudiantRepo.save(f);
    }

    @Override
    public Etudiant retrieveEtudiant(long idEtudiant) {
        return etudiantRepo.findById(idEtudiant).orElse(null);
    }

    @Override
    public void removeEtudiant(long idEtudiant) { etudiantRepo.deleteById(idEtudiant);
    }
}
