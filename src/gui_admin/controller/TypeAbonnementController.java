package gui_admin.controller;

import entite.TypeAbonnement;
import gui_admin.view.types_abonnement.Edit;
import gui_admin.view.types_abonnement.TypeAbonnementPanel;
import gui_util.GenericCrudController;


public class TypeAbonnementController extends GenericCrudController<TypeAbonnement> {

    public TypeAbonnementController(TypeAbonnementPanel panel) {
        super(new service.TypeAbonnementService(), new Edit(new TypeAbonnement()), panel);
    }
    @Override
    protected TypeAbonnement creerNouvelObjet() {
        return new TypeAbonnement();
    }

}
