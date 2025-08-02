package service;

import dao.DemandeInscriptionDao;
import entite.Client;
import entite.DemandeInscription;

import java.util.List;

public class DemandeInscriptionService extends GenericService <DemandeInscription, Integer> {

    public DemandeInscriptionService() {
        super(new DemandeInscriptionDao());
    }


    @Override
    public void ajouter(DemandeInscription c){
        dao.ajouter(c);
    }
    @Override
    public void modifier(DemandeInscription c){
        dao.modifier(c);
    }
    @Override
    public void supprimer(DemandeInscription c){
        dao.supprimer(c);
    }
    @Override
    public DemandeInscription trouver(Integer id){
        return (DemandeInscription) dao.trouver(id);
    }

    @Override
    public List<DemandeInscription> listerTous() {
        return dao.listerTous();
    }
}
