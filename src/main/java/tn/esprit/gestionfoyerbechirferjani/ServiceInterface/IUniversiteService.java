package tn.esprit.gestionfoyerbechirferjani.ServiceInterface;

import tn.esprit.gestionfoyerbechirferjani.Entity.Universite;

import java.util.List;

public interface IUniversiteService {
    List<Universite> retrieveAllUniversites();
    Universite addUniversite (Universite f);
    Universite updateUniversite (Universite f);
    Universite retrieveUniversite (long idUniversite);
    void removeUniversite (long idUniversite);
    Universite affecterFoyerAUniversite (long idFoyer, String nomUniversite);
    Universite desaffecterFoyerAUniversite (long idUniversite) ;

}
