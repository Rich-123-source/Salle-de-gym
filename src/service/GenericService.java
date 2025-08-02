package service;

import dao.GenericDao;

import java.util.List;

public  abstract class GenericService  <Entity,Key>{

    protected GenericDao  dao;

    public GenericService(GenericDao dao){

        this.dao = dao;
    }

    public  void ajouter(Entity entite) {

        dao.ajouter(entite);
    }

    public void modifier(Entity entity) {

        dao.modifier(entity);
    }

    public void supprimer(Entity entity) {

        dao.supprimer(entity);
    }
    public Entity trouver(Key id){
        return (Entity) dao.trouver(id);
    }
    public List<Entity> listerTous(){

        return null;
    }
}



