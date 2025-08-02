package service;
import dao.ClientDao;
import entite.Client;

import java.util.List;

public class ClientService extends GenericService <Client, Integer> {

    public ClientService() {
        super(new ClientDao());
    }
    @Override
    public void ajouter(Client c){
        dao.ajouter(c);
    }
    @Override
    public void modifier(Client c){
        dao.modifier(c);
    }
    @Override
    public void supprimer(Client c){
        dao.supprimer(c);
    }
    @Override
    public Client trouver(Integer id){
        return (Client) dao.trouver(id);
    }
    @Override
    public List<Client> listerTous() {
        return dao.listerTous();
    }
    public Client trouverParEmail(String email) {
        List<Client> clients = listerTous();
        for (Client c : clients) {
            if (c.getEmail().equalsIgnoreCase(email)) {
                return c;
            }
        }
        return null;
    }

}
