package dao;

public class HoraireDao extends GenericDao{
    public HoraireDao() {
        super();
        classEntity = entite.Horaire.class;
        primaryKeyName = "id";
    }
}
