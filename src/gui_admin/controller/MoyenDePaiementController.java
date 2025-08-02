package gui_admin.controller;

import entite.Client;
import entite.MoyenDePaiement;
import gui_admin.view.moyens_paiement.Edit;
import gui_admin.view.moyens_paiement.MoyenPaiementPanel;
import gui_util.GenericCrudController;
import service.MoyenDePaiementService;

public class MoyenDePaiementController extends GenericCrudController<MoyenDePaiement> {

    public MoyenDePaiementController(MoyenPaiementPanel moyenPaiementPanel) {
        super(new MoyenDePaiementService(), new Edit(new MoyenDePaiement()), moyenPaiementPanel);
    }
    @Override
    protected MoyenDePaiement creerNouvelObjet() {
        return new MoyenDePaiement();
    }

}
