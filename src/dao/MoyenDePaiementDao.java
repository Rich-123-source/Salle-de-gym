package dao;

import entite.MoyenDePaiement;

public class MoyenDePaiementDao extends GenericDao <MoyenDePaiement, Integer> {

    public MoyenDePaiementDao() {
        super();
        classEntity = MoyenDePaiement.class;
        primaryKeyName = "code";
    }

}
