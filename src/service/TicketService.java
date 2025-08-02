package service;

import dao.TicketDao;
import entite.Client;
import entite.Ticket;

import java.util.List;

public class TicketService extends GenericService <Ticket, Integer> {

    public TicketService() {
        super(new TicketDao());
    }

    @Override
    public void ajouter(Ticket ticket){
        dao.ajouter(ticket);
    }
    @Override
    public void modifier(Ticket ticket){
        dao.modifier(ticket);
    }
    @Override
    public void supprimer(Ticket ticket){
        dao.supprimer(ticket);
    }
    @Override
    public Ticket trouver(Integer id){
        return (Ticket) dao.trouver(id);
    }

    @Override
    public List<Ticket> listerTous() {
        return dao.listerTous();
    }

}
