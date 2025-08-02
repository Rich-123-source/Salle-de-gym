package gui_admin.controller;

import entite.Client;
import entite.Horaire;
import gui_admin.view.horaire.Edit;
import gui_admin.view.horaire.HorairePanel;
import gui_util.GenericCrudController;
import service.HoraireService;

public class HoraireController extends GenericCrudController<Horaire> {

    public HoraireController(HorairePanel panel) {
        super(new HoraireService(), new Edit(new Horaire()),panel);
    }
    @Override
    protected Horaire creerNouvelObjet() {
        return new Horaire();
    }
}
