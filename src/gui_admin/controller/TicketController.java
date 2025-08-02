package gui_admin.controller;

import entite.Client;
import entite.Ticket;
import gui_admin.view.ticket.Edit;
import gui_admin.view.ticket.TicketPanel;
import gui_util.GenericCrudController;
import service.TicketService;

public class TicketController extends GenericCrudController<Ticket> {

    public TicketController(TicketPanel panel) {
        super(new TicketService(), new Edit(new Ticket()), panel);
    }
    @Override
    protected Ticket creerNouvelObjet() {
        return new Ticket();
    }

}
