package gui_client;

import entite.Abonnement;
import entite.Membre;
import entite.Paiement;
import service.AbonnementService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PaiementsClientPanel extends JPanel {
    private JTable table = new JTable();
    private DefaultTableModel model;
    private Membre membre;
    private JButton souscrireButton = new JButton("Souscrire à un abonnement");
    private AbonnementService aboService = new AbonnementService();

    public PaiementsClientPanel(Membre membre) {
        this.membre = membre;
        model = new DefaultTableModel(new String[]{"Date", "Montant", "Moyen"}, 0);
        table.setModel(model);
        setLayout(new BorderLayout());
        add(new JScrollPane(table), BorderLayout.CENTER);

        chargerPaiements();
        JPanel btnPanel = new JPanel();
        btnPanel.add(souscrireButton);
        add(btnPanel, BorderLayout.SOUTH);
        souscrireButton.addActionListener(e -> souscrireAbonnement());
    }

    private void chargerPaiements() {
        for (Abonnement abo : membre.getAbonnements()) {
            Paiement p = abo.getPaiement();
            if (p != null) {
                model.addRow(new Object[]{
                        p.getDateDePaiement(),
                        p.getMontant(),
                        p.getMoyen().getLibelle()
                });
            }
        }
    }

    private void souscrireAbonnement() {
        if (aboService.hasAbonnementActif(membre)) {
            JOptionPane.showMessageDialog(this, "Vous avez déjà un abonnement actif. Veuillez attendre son expiration avant d'en souscrire un nouveau.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        JFrame formFrame = new JFrame("Souscription à un abonnement");
        formFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        formFrame.setSize(400, 350);
        formFrame.setLocationRelativeTo(this);
        FormulaireSouscriptionPanel formPanel = new FormulaireSouscriptionPanel(membre, () -> {
            model.setRowCount(0);
            chargerPaiements();
            JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
            for (Component comp : topFrame.getContentPane().getComponents()) {
                if (comp instanceof gui_client.HistoriqueAbonnementsPanel) {
                    ((gui_client.HistoriqueAbonnementsPanel) comp).actualiserTable();
                }
                if (comp instanceof gui_admin.view.moyens_paiement.MoyenPaiementPanel) {
                    ((gui_admin.view.moyens_paiement.MoyenPaiementPanel) comp).updateTable(new service.MoyenDePaiementService().listerTous());
                }
                if (comp instanceof gui_admin.view.types_abonnement.TypeAbonnementPanel) {
                    ((gui_admin.view.types_abonnement.TypeAbonnementPanel) comp).updateTable(new service.TypeAbonnementService().listerTous());
                }
            }
        });
        formFrame.add(formPanel);
        formFrame.setVisible(true);
    }

}
