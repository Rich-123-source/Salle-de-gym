package dao;

public class TicketDao extends GenericDao<entite.Ticket, Integer> {

    public TicketDao() {
        super();
        classEntity = entite.Ticket.class;
        primaryKeyName = "id";
    }
}
