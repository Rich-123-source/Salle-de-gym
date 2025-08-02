package service;

import dao.SeanceDao;
import entite.Client;
import entite.Seance;

import java.util.List;

public class SeanceService extends GenericService<Seance, Integer> {

    public SeanceService() {
        super(new SeanceDao());
    }

    @Override
    public void ajouter(Seance seance){
        dao.ajouter(seance);
    }
    @Override
    public void modifier(Seance c){
        dao.modifier(c);
    }
    @Override
    public void supprimer(Seance seance){
        dao.supprimer(seance);
    }
    @Override
    public Seance trouver(Integer id){
        return (Seance) dao.trouver(id);
    }

    @Override
    public List<Seance> listerTous() {
        return dao.listerTous();
    }


}
