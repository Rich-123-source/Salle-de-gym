package dao;

import entite.Abonnement;

public class AbonnementDao extends GenericDao<Abonnement, Integer> {
    public AbonnementDao() {
        super();
        classEntity = Abonnement.class;
        primaryKeyName = "id";
    }
}
