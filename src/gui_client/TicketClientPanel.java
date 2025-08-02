package gui_client;

import entite.Client;
import entite.Membre;
import entite.Ticket;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TicketClientPanel extends JPanel {
    private JTable table = new JTable();
    private DefaultTableModel model;
    private Membre membre;

    public TicketClientPanel(Membre membre) {
        this.membre = membre;
        model = new DefaultTableModel(new String[]{"Nb Séances", "Montant"}, 0);
        table.setModel(model);
        setLayout(new BorderLayout());
        add(new JScrollPane(table), BorderLayout.CENTER);

        chargerTickets();
    }

    private void chargerTickets() {
        Client client = membre.getClient();
        if (client != null) {
            for (Ticket t : client.getTickets()) {
                model.addRow(new Object[]{
                        t.getNombreDeSeances(),
                        t.getMontant()
                });
            }
        }
    }
}

