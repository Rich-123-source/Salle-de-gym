package service;

import dao.SalleDao;
import entite.Client;
import entite.Salle;

import java.util.List;

public class SalleService extends GenericService<Salle, Integer> {

  public SalleService() {
    super(new SalleDao());
  }

  @Override
  public void ajouter(Salle salle){
    dao.ajouter(salle);
  }
  @Override
  public void modifier(Salle salle){
    dao.modifier(salle);
  }
  @Override
  public void supprimer(Salle salle){
    dao.supprimer(salle);
  }
  @Override
  public Salle trouver(Integer id){
    return (Salle) dao.trouver(id);
  }
  @Override
  public List<Salle> listerTous() {
    return this.dao.listerTous();
  }
}
