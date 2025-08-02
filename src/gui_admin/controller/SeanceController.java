package gui_admin.controller;

import entite.Client;
import entite.Seance;

import gui_admin.view.seance.Edit;
import gui_admin.view.seance.SeancePanel;
import gui_util.GenericCrudController;
import service.SeanceService;

public class SeanceController extends GenericCrudController<Seance> {

    public SeanceController(SeancePanel panel) {
        super(new SeanceService(), new Edit(new Seance()), panel);
    }
    @Override
    protected Seance creerNouvelObjet() {
        return new Seance();
    }

}
