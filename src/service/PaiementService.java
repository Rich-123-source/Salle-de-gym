package service;

import dao.PaiementDao;
import entite.Client;
import entite.Paiement;

import java.util.List;

public class PaiementService extends GenericService<Paiement, Integer> {

    public PaiementService() {
        super(new PaiementDao());
    }

    @Override
    public void ajouter(Paiement paiement){
        dao.ajouter(paiement);
    }
    @Override
    public void modifier(Paiement paiement){
        dao.modifier(paiement);
    }
    @Override
    public void supprimer(Paiement paiement){
        dao.supprimer(paiement);
    }
    @Override
    public Paiement trouver(Integer id){
        return (Paiement) dao.trouver(id);
    }

    @Override
    public List<Paiement> listerTous() {
        return dao.listerTous();
    }



}
