package gui_client.service;

import dao.GenericDao;
import entite.Client;
import entite.Membre;

import javax.swing.*;
import java.util.List;

public class ClientService {
    private GenericDao<Membre, Integer> membreDao;

    public ClientService() {
        membreDao = new GenericDao<>(Membre.class, "id");
    }

    public Membre login(String nom, String email) {
        List<Membre> membres = membreDao.listerTous();
        for (Membre m : membres) {
            Client c = m.getClient();
            if (c != null && c.getNom().equalsIgnoreCase(nom) && c.getEmail().equals(email)) {
                return m;
            }
        }
        return null;
    }
}
