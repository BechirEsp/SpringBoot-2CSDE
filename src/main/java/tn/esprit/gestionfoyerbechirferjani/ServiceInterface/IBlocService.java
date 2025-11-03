package tn.esprit.gestionfoyerbechirferjani.ServiceInterface;



import tn.esprit.gestionfoyerbechirferjani.Entity.Bloc;

import java.util.List;

public interface IBlocService {
    List<Bloc> retrieveAllBlocs();
    Bloc addBloc (Bloc f);
    Bloc updateBloc (Bloc f);
    Bloc retrieveBloc (long idBloc);
    void removeBloc (long idBloc);
    Bloc affecterChambresABloc(List<Long> numChambre, long idBloc) ;
}
