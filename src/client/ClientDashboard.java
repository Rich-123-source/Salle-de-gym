package client;

import entite.Membre;
import gui_client.HistoriqueAbonnementsPanel;
import gui_client.PaiementsClientPanel;
import gui_client.TicketClientPanel;

import javax.swing.*;
import java.awt.*;

public class ClientDashboard extends JFrame {
    public ClientDashboard(Membre membre) {
        setTitle("Espace Membre");
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Mes abonnements", new HistoriqueAbonnementsPanel(membre));
        tabs.add("Paiements", new PaiementsClientPanel(membre));
        tabs.add("Tickets", new TicketClientPanel(membre));

        add(tabs, BorderLayout.CENTER);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

}

