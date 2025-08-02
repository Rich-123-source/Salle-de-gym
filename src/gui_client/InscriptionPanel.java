package gui_client;

import entite.Client;
import entite.DemandeInscription;
import service.DemandeInscriptionService;
import service.ClientService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class InscriptionPanel extends JPanel {
    private JTextField  nomField = new JTextField(20);
    private JTextField prenomField = new JTextField(20);
    private JTextField dateNaissanceField = new JTextField(20);
    private JTextField  emailField = new JTextField(20);
    private JButton envoyerButton = new JButton("Envoyer ma demande");

    DemandeInscriptionService demandeInscriptionService = new DemandeInscriptionService();
    public InscriptionPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbd = new GridBagConstraints();
        gbd.insets = new Insets(5, 5, 5, 5);
        gbd.gridx = 0;
        add(new Label("Nom: "), gbd);
        gbd.gridx = 1;
        add(nomField,gbd);
        gbd.gridx = 0;
        gbd.gridy = 1;
        add(new Label("Prenom: "), gbd);
        gbd.gridx = 1;
        add(prenomField,gbd);
        gbd.gridx = 0;
        gbd.gridy = 2;
        add(new Label("Date Naissance: "), gbd);
        gbd.gridx = 1;
        add(dateNaissanceField,gbd);
        gbd.gridx = 0;
        gbd.gridy = 3;
        add(new Label("Email: "), gbd);
        gbd.gridx = 1;
        add(emailField,gbd);
        gbd.gridx = 0;
        gbd.gridy = 4;
        gbd.gridwidth = 2;
        add(envoyerButton,gbd);

        envoyerButton.addActionListener(e -> envoyerDemande());
    }
    private void envoyerDemande() {
        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String dateNaissanceText = dateNaissanceField.getText().trim();
        String email = emailField.getText().trim();
        ClientService clientService = new ClientService();

        if (nom.isEmpty() || prenom.isEmpty() || dateNaissanceText.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tous les champs sont obligatoires", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            JOptionPane.showMessageDialog(this, "Format d’email invalide", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalDate dateNaissance;
        try {
            dateNaissance = LocalDate.parse(dateNaissanceText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Date de naissance invalide (format attendu : AAAA-MM-JJ)", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Client client = new Client();
        client.setNom(nom);
        client.setPrenom(prenom);
        client.setEmail(email);
        client.setDateNaissance(dateNaissance);
        clientService.ajouter(client);
        Client clientEnBase = clientService.trouverParEmail(email);
        if (clientEnBase == null) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la création du client.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        DemandeInscription demande = new DemandeInscription();
        demande.setClient(clientEnBase);
        demande.setDateDeDemande(LocalDate.now());

        try {
            demandeInscriptionService.ajouter(demande);
            JOptionPane.showMessageDialog(this, " Demande envoyée avec succès !");
            nomField.setText("");
            prenomField.setText("");
            dateNaissanceField.setText("");
            emailField.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Erreur lors de l’envoi de la demande : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }


}
