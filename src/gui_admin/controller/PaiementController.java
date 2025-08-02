package gui_admin.controller;

import entite.Paiement;
import gui_admin.view.paiement.Edit;
import gui_admin.view.paiement.PaiementPanel;
import gui_util.GenericCrudController;
import service.PaiementService;

public class PaiementController extends GenericCrudController<Paiement> {

    public PaiementController(PaiementPanel panel) {
        super(new PaiementService(), new Edit(new Paiement()), panel);
    }
    @Override
    protected Paiement creerNouvelObjet() {
        return new Paiement();
    }
}
