package tn.esprit.gestionfoyerbechirferjani.ServiceInterface;

import tn.esprit.gestionfoyerbechirferjani.Entity.Etudiant;

import java.util.List;

public interface IEtudiantService {
    List<Etudiant> retrieveAllEtudiants();
    Etudiant addEtudiant (Etudiant f);
    Etudiant updateEtudiant (Etudiant f);
    Etudiant retrieveEtudiant (long idEtudiant);
    void removeEtudiant (long idEtudiant);
}
