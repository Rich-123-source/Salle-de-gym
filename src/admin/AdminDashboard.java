package admin;

import gui_admin.controller.*;
import gui_admin.view.abonnement.AbonnementPanel;
import gui_admin.view.client.ClientPanel;
import gui_admin.view.demandes_inscription.DemandesInscriptionPanel;
import gui_admin.view.equipement.EquipementPanel;
import gui_admin.view.horaire.HorairePanel;
import gui_admin.view.membre.MembrePanel;
import gui_admin.view.moyens_paiement.MoyenPaiementPanel;
import gui_admin.view.paiement.PaiementPanel;
import gui_admin.view.salle.SallePanel;
import gui_admin.view.seance.SeancePanel;
import gui_admin.view.ticket.TicketPanel;
import gui_admin.view.types_abonnement.TypeAbonnementPanel;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {
    private final JPanel contentPane;
    private  final CardLayout cardLayout;

    public AdminDashboard() {
        setTitle("D'aminsitration : Salle de sport");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        cardLayout = new CardLayout();
        contentPane = new JPanel(cardLayout);

        AbonnementPanel abonnementPanel = new AbonnementPanel();
        new AbonnementController(abonnementPanel);

        ClientPanel clientPanel = new ClientPanel();
        new ClientController(clientPanel);

        DemandesInscriptionPanel demandesInscriptionPanel = new DemandesInscriptionPanel();
        new DemandeInscriptionController(demandesInscriptionPanel);

        EquipementPanel equipementPanel = new EquipementPanel();
        new EquipementController(equipementPanel);

        HorairePanel horairePanel = new HorairePanel();
        new HoraireController(horairePanel);

        MembrePanel membrePanel = new MembrePanel();
        new MembreController(membrePanel);

        MoyenPaiementPanel moyenPaiementPanel = new MoyenPaiementPanel();
        new MoyenDePaiementController(moyenPaiementPanel);

        PaiementPanel paiementPanel = new PaiementPanel();
        new PaiementController(paiementPanel);

        SallePanel sallePanel = new SallePanel();
        new SalleController(sallePanel);

        SeancePanel seancePanel = new SeancePanel();
        new SeanceController(seancePanel);

        TicketPanel ticketPanel = new TicketPanel();
        new TicketController(ticketPanel);

        TypeAbonnementPanel typeAbonnementPanel = new TypeAbonnementPanel();
        new TypeAbonnementController(typeAbonnementPanel);

        contentPane.add(abonnementPanel,"ABONNEMENT");
        contentPane.add(clientPanel,"CLIENT");
        contentPane.add(demandesInscriptionPanel,"DEMANDE INSCRIPTION");
        contentPane.add(equipementPanel,"EQUIPEMENT");
        contentPane.add(horairePanel,"HORAIRE");
        contentPane.add(membrePanel,"MEMBRE");
        contentPane.add(moyenPaiementPanel,"MOYEN PAIEMENT");
        contentPane.add(paiementPanel,"PAIEMENT");
        contentPane.add(sallePanel,"SALLE");
        contentPane.add(seancePanel,"SEANCE");
        contentPane.add(ticketPanel,"TICKET");
        contentPane.add(typeAbonnementPanel,"TYPE ABONNEMENT");

        add(createNavigationPanel(), BorderLayout.WEST);
        add(contentPane, BorderLayout.CENTER);
        cardLayout.show(contentPane, "ABONNEMENT");
    }

    private JPanel createNavigationPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        panel.setBackground(new Color(45, 52, 54));

        JLabel menuLabeled = new JLabel("<html><font color='white'><b>MENU</b></font></html>");
        panel.add(menuLabeled);

        panel.add(createNavButton("Gérer les abonnements", "ABONNEMENT"));
        panel.add(createNavButton("Gérer les Clients", "CLIENT"));
        panel.add(createNavButton("Gérer les Demandes Inscriptions ", "DEMANDE INSCRIPTION"));
        panel.add(createNavButton("Gérer les Equipements", "EQUIPEMENT"));
        panel.add(createNavButton("Gérer les Horaires", "HORAIRE"));
        panel.add(createNavButton("Gérer les Membres", "MEMBRE"));
        panel.add(createNavButton("Gérer les Moyens de Paiement", "MOYEN PAIEMENT"));
        panel.add(createNavButton("Gérer les Paiements", "PAIEMENT"));
        panel.add(createNavButton("Gérer les Salles", "SALLE"));
        panel.add(createNavButton("Gérer les Seances", "SEANCE"));
        panel.add(createNavButton("Gérer les Tickets", "TICKET"));
        panel.add(createNavButton("Gérer les Types Abonnements", "TYPE ABONNEMENT"));
        return panel;
    }

    private JButton createNavButton(String text, String cardName) {
        JButton button = new JButton(text);
        button.setForeground(Color.BLACK);
        button.setBackground(new Color(99, 110, 114));
        button.setBorderPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(129, 140, 144));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(99, 110, 114));
            }
        });

        button.addActionListener(e -> cardLayout.show(contentPane, cardName));
        return button;
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminDashboard().setVisible(true));
    }
}

