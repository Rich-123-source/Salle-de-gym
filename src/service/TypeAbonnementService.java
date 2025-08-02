package service;

import dao.TypeAbonnementDao;
import entite.TypeAbonnement;

import java.util.List;

public class TypeAbonnementService extends GenericService <TypeAbonnement, String> {

    public TypeAbonnementService() {
        super(new TypeAbonnementDao());
    }

    @Override
    public void ajouter(TypeAbonnement typeAbonnement){
        dao.ajouter(typeAbonnement);
    }
    @Override
    public void modifier(TypeAbonnement typeAbonnement){
        dao.modifier(typeAbonnement);
    }
    @Override
    public void supprimer(TypeAbonnement typeAbonnement){
        dao.supprimer(typeAbonnement);
    }
    @Override
    public TypeAbonnement trouver(String code){
        return (TypeAbonnement) dao.trouver(code);
    }

    @Override
    public List<TypeAbonnement> listerTous() {
        return dao.listerTous();
    }

}
