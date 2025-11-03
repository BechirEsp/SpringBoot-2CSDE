package tn.esprit.gestionfoyerbechirferjani.ServiceInterface;


import tn.esprit.gestionfoyerbechirferjani.Entity.Chambre;

import java.util.List;

public interface IChambreService {
    List<Chambre> retrieveAllChambres();
    Chambre addChambre (Chambre f);
    Chambre updateChambre (Chambre f);
    Chambre retrieveChambre (long idChambre);
    void removeChambre (long idChambre);
    List<Chambre> fetchChambresByUniversityName(String nomUniversite);
}
