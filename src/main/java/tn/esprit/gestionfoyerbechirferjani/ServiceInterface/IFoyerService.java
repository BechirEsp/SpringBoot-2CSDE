package tn.esprit.gestionfoyerbechirferjani.ServiceInterface;

import tn.esprit.gestionfoyerbechirferjani.Entity.Foyer;
import tn.esprit.gestionfoyerbechirferjani.Entity.TypeChambre;

import java.util.List;

public interface IFoyerService {
    List<Foyer> retrieveAllFoyers();
    Foyer addFoyer (Foyer f);
    Foyer updateFoyer (Foyer f);
    Foyer retrieveFoyer (long idFoyer);
    void removeFoyer (long idFoyer);
    List<Foyer> getbyTypeChambreAndNomEtudiant(TypeChambre type, String nomEt);
    Foyer ajouterFoyerEtAffecterAUniversite (Foyer foyer, long idUniversite) ;
}
