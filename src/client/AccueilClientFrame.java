package client;

import entite.Membre;
import gui_client.InscriptionPanel;
import gui_client.LoginDialog;
import service.ClientService;

import javax.swing.*;
import java.awt.*;

public class AccueilClientFrame extends JFrame {

    public AccueilClientFrame() {
        setTitle("Bienvenue à Mousson Gym");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel(" Mousson Gym", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        JTextArea descriptionArea = new JTextArea(
                "Bienvenue chez Mousson Gym ! \n\n" +
                        " Horaires : 6h à 22h tous les jours\n" +
                        " Services : Musculation, Yoga, Cardio, Nutrition\n" +
                        " Adresse : Quartier Kohe, Lomé\n\n" +
                        "Inscrivez-vous dès aujourd'hui ou connectez-vous à votre espace membre !"
        );
        descriptionArea.setEditable(false);
        descriptionArea.setFont(new Font("SansSerif", Font.PLAIN, 16));
        descriptionArea.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        centerPanel.add(descriptionArea);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton inscriptionButton = new JButton(" S'inscrire");
        JButton connexionButton = new JButton(" Se connecter");

        buttonPanel.add(inscriptionButton);
        buttonPanel.add(connexionButton);
        centerPanel.add(buttonPanel);

        add(centerPanel, BorderLayout.CENTER);

        JLabel footer = new JLabel(" Contact : +228 90 12 34 56 |  Instagram : @moussongym", SwingConstants.CENTER);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(footer, BorderLayout.SOUTH);


        inscriptionButton.addActionListener(e -> new JFrame() {{
            setTitle("Inscription");
            add(new InscriptionPanel());
            pack();
            setLocationRelativeTo(null);
            setVisible(true);
        }});


        connexionButton.addActionListener(e -> {
            ClientService clientService = new ClientService();
            LoginDialog loginDialog = new LoginDialog(this, clientService); // à créer
            Membre membreConnecte = loginDialog.getMembre();
            if (membreConnecte != null) {
                new ClientDashboard(membreConnecte);
                dispose();
            }
        });

        setLocationRelativeTo(null);
        //setVisible(true);
    }

    public static void main(String[] args) {
        //Membre membre = new Membre();
        SwingUtilities.invokeLater(() -> new AccueilClientFrame().setVisible(true));
    }

}
