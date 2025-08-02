package service;

import dao.MembreDao;
import entite.Client;
import entite.Membre;

import java.util.List;

public class MembreService extends GenericService<Membre, Integer> {

    public MembreService() {
        super(new MembreDao());
    }


    @Override
    public void ajouter(Membre m){
        m.setId(null);
        dao.ajouter(m);
    }
    @Override
    public void modifier(Membre m){
        dao.modifier(m);
    }
    @Override
    public void supprimer(Membre m){
        dao.supprimer(m);
    }
    @Override
    public Membre trouver(Integer id){
        return (Membre) dao.trouver(id);
    }

    @Override
    public List<Membre> listerTous() {
        return dao.listerTous();
    }

    public Membre findByClient(Client client) {
        return ((dao.MembreDao) dao).findByClient(client);
    }
}
