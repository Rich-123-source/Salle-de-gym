package gui_admin.controller;

import entite.Client;
import entite.Salle;
import gui_admin.view.salle.Edit;
import gui_admin.view.salle.SallePanel;
import gui_util.GenericCrudController;
import service.SalleService;

public class SalleController extends GenericCrudController<Salle> {
    public SalleController(SallePanel panel) {
        super(new SalleService(), new Edit(new Salle()),panel);
    }
    @Override
    protected Salle creerNouvelObjet() {
        return new Salle();
    }

}
