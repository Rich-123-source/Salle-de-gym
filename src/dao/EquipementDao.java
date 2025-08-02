package dao;

import entite.Equipement;

public class EquipementDao extends GenericDao<Equipement,Integer>{
    public EquipementDao(){
        super();
        classEntity = Equipement.class;
        primaryKeyName = "id";
    }
}
