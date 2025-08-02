package dao;

public class PaiementDao extends GenericDao<entite.Paiement, Integer> {

    public PaiementDao() {
        super();
        classEntity = entite.Paiement.class;
        primaryKeyName = "id";
    }

}
