package service;

import dao.HoraireDao;
import entite.Client;
import entite.Horaire;

import java.util.List;

public class HoraireService extends GenericService <Horaire, Integer> {

    public HoraireService() {
        super(new HoraireDao());
    }

    @Override
    public void ajouter(Horaire h){
        dao.ajouter(h);
    }
    @Override
    public void modifier(Horaire h){
        dao.modifier(h);
    }
    @Override
    public void supprimer(Horaire h){
        dao.supprimer(h);
    }
    @Override
    public Horaire trouver(Integer id){
        return (Horaire) dao.trouver(id);
    }

    @Override
    public List<Horaire> listerTous() {
        return dao.listerTous();
    }

}
