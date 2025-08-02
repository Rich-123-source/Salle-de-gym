package gui_admin.controller;

import entite.Client;
import entite.DemandeInscription;
import gui_admin.view.demandes_inscription.DemandesInscriptionPanel;
import gui_admin.view.demandes_inscription.Edit;
import gui_util.GenericCrudController;
import service.DemandeInscriptionService;

public class DemandeInscriptionController extends GenericCrudController<DemandeInscription> {

    public DemandeInscriptionController(DemandesInscriptionPanel panel) {

        super(new DemandeInscriptionService(), new Edit(new DemandeInscription()), panel);
    }
    @Override
    protected DemandeInscription creerNouvelObjet() {
        return new DemandeInscription();
    }
}
