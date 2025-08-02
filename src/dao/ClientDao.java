package dao;

import entite.Client;

public class ClientDao extends GenericDao<Client, Integer> {

    public ClientDao() {
        super();
        classEntity = Client.class;
        primaryKeyName = "id";
    }

}
