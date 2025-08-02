package service;

import dao.MoyenDePaiementDao;
import entite.Client;
import entite.MoyenDePaiement;

import java.util.List;

public class MoyenDePaiementService extends GenericService<MoyenDePaiement, String> {

    public MoyenDePaiementService() {
        super(new MoyenDePaiementDao());
    }


    @Override
    public void ajouter(MoyenDePaiement moyenDePaiement){
        dao.ajouter(moyenDePaiement);
    }
    @Override
    public void modifier(MoyenDePaiement moyenDePaiement){
        dao.modifier(moyenDePaiement);
    }
    @Override
    public void supprimer(MoyenDePaiement moyenDePaiement){
        dao.supprimer(moyenDePaiement);
    }
    @Override
    public MoyenDePaiement trouver(String code){
        return (MoyenDePaiement) dao.trouver(code);
    }

    public List<MoyenDePaiement> listerTous() {
        return dao.listerTous();
    }


}
