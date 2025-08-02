package gui_admin.controller;

import entite.Membre;
import gui_admin.view.membre.Edit;
import gui_admin.view.membre.MembrePanel;
import gui_util.GenericCrudController;
import service.MembreService;

public class MembreController extends GenericCrudController<Membre> {

    public MembreController(MembrePanel panel) {
        super(new MembreService(), new Edit(new Membre()), panel);
    }
    @Override
    protected Membre creerNouvelObjet() {
        return new Membre();
    }
}
