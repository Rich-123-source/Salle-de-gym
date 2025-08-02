package service;

import dao.AbonnementDao;
import entite.Abonnement;
import entite.Membre;

import java.util.List;

public class AbonnementService extends GenericService<Abonnement, Integer> {

    public AbonnementService() {
        super(new AbonnementDao());
    }

    @Override
    public void ajouter(Abonnement a){
        dao.ajouter(a);
    }

    @Override
    public void modifier(Abonnement a){
        dao.modifier(a);
    }

    @Override
    public void supprimer(Abonnement a){
        dao.supprimer(a);
    }

    @Override
    public Abonnement trouver(Integer id){
        return (Abonnement) dao.trouver(id);
    }

    @Override
    public List<Abonnement> listerTous() {
        return dao.listerTous();
    }

    public boolean hasAbonnementActif(Membre membre) {
        List<Abonnement> abonnements = membre.getAbonnements();
        java.time.LocalDate today = java.time.LocalDate.now();
        for (Abonnement a : abonnements) {
            if (a.getDateFin() != null && !today.isAfter(a.getDateFin())) {
                return true;
            }
        }
        return false;
    }

}
