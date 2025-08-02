package gui_client;

import entite.Membre;
import gui_client.service.ClientService;

import javax.swing.*;
import java.awt.*;

public class LoginDialog extends JDialog {
    private JTextField emailField = new JTextField(20);
    private JTextField nomField = new JTextField(20);
    private JButton loginButton = new JButton("Se connecter");
    private Membre membreConnecte;

    public LoginDialog(JFrame parent, service.ClientService clientService) {
        super(parent, "Connexion Client", true);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Nom :"), gbc);
        gbc.gridx = 1;
        add(nomField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Email :"), gbc);
        gbc.gridx = 1;
        add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        add(loginButton, gbc);

        loginButton.addActionListener(e -> {
            String nom = nomField.getText().trim();
            String email = emailField.getText().trim();

            ClientService ClientService = new ClientService();
            membreConnecte = ClientService.login(nom, email);
            if (membreConnecte != null) {
                if (membreConnecte.getClient() != null) {
                    JOptionPane.showMessageDialog(this, "Connexion réussie !");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Votre inscription n'a pas encore été validée par l'administrateur.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Nom ou email incorrect");
            }
        });

        pack();
        setLocationRelativeTo(parent);
        setVisible(true);
    }

    public Membre getMembre() {
        return membreConnecte;
    }
}
