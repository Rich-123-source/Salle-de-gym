package service;

import dao.EquipementDao;
import entite.Client;
import entite.Equipement;
import gui_util.GenericEdit;

import java.util.List;

public class EquipementService extends GenericService <Equipement , Integer> {

    public EquipementService() {
        super( new EquipementDao());
    }

    @Override
    public void ajouter(Equipement e){
        dao.ajouter(e);
    }
    @Override
    public void modifier(Equipement e){
        dao.modifier(e);
    }
    @Override
    public void supprimer(Equipement e){
        dao.supprimer(e);
    }
    @Override
    public Equipement trouver(Integer id){
        return (Equipement) dao.trouver(id);
    }

    @Override
    public List<Equipement> listerTous() {
        return dao.listerTous();
    }
}
