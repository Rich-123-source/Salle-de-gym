package dao;

import entite.Seance;

public class SeanceDao extends GenericDao<Seance, Integer> {
    public SeanceDao() {
        super();
        classEntity = entite.Seance.class;
        primaryKeyName = "id";
    }
}
