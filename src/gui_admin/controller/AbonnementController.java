package gui_admin.controller;

import entite.Abonnement;

import gui_admin.view.abonnement.AbonnementPanel;
import gui_admin.view.abonnement.Edit;
import gui_util.GenericCrudController;
import service.AbonnementService;

public class AbonnementController extends GenericCrudController<Abonnement> {

    public AbonnementController(AbonnementPanel listPanel) {
        super(new AbonnementService(), new Edit(new Abonnement()), listPanel);
    }

    @Override
    protected Abonnement creerNouvelObjet() {
        return new Abonnement();
    }
}
