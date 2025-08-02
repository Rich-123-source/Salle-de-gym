package gui_client;

import entite.Abonnement;
import entite.Membre;
import service.AbonnementService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class HistoriqueAbonnementsPanel extends JPanel {
    private JTable table = new JTable();
    private DefaultTableModel model;
    private Membre membre;
    private AbonnementService aboService = new AbonnementService();

    public HistoriqueAbonnementsPanel(Membre membre) {
        this.membre = membre;
        model = new DefaultTableModel(new String[]{
                "Type", "Début", "Fin", "Statut"
        }, 0);
        table.setModel(model);
        setLayout(new BorderLayout());
        add(new JScrollPane(table), BorderLayout.CENTER);

        chargerAbonnements();
    }

    private void chargerAbonnements() {
        List<Abonnement> abonnements = membre.getAbonnements();
        for (Abonnement a : abonnements) {
            String type = (a.getType() != null) ? a.getType().getLibelle() : "—";
            String debut = a.getDateDebut().toString();
            String fin = a.getDateFin().toString();
            String statut = LocalDate.now().isBefore(a.getDateFin()) ? "ACTIF" : "EXPIRE";

            model.addRow(new Object[]{type, debut, fin, statut});
        }
    }

    public void actualiserTable() {
        model.setRowCount(0);
        chargerAbonnements();
    }
}
