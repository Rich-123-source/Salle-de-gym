package gui_admin.controller;

import entite.Equipement;
import gui_admin.view.equipement.Edit;
import gui_admin.view.equipement.EquipementPanel;
import gui_util.GenericCrudController;
import service.EquipementService;

public class EquipementController extends GenericCrudController<Equipement> {

    public EquipementController(EquipementPanel equipementPanel) {
        super(new EquipementService(), new Edit(new Equipement()), equipementPanel);
    }
    @Override
    protected Equipement creerNouvelObjet() {
        return new Equipement();
    }
}
