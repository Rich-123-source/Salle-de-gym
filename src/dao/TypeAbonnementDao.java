package dao;

import entite.TypeAbonnement;

public class TypeAbonnementDao extends GenericDao <TypeAbonnement, String>{

    public TypeAbonnementDao() {
        super();
        classEntity = TypeAbonnement.class;
        primaryKeyName = "code";
    }
}
