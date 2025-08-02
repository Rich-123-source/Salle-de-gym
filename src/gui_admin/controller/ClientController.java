package gui_admin.controller;


import entite.Client;
import gui_admin.view.client.ClientPanel;
import gui_admin.view.client.Edit;
import gui_util.GenericCrudController;
import service.ClientService;


public  class ClientController extends GenericCrudController<Client> {

    public ClientController(ClientPanel listPanel) {
        super(new ClientService(), new Edit(new Client()), listPanel);
    }

    @Override
    protected Client creerNouvelObjet() {
        return new Client();
    }
}
