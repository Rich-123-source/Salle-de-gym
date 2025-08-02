package dao;

import entite.Salle;

import javax.persistence.Query;
import java.util.List;

public class SalleDao extends GenericDao<Salle, Integer> {
    public SalleDao() {
        super();
        classEntity = Salle.class;
        primaryKeyName = "id";
    }

}
