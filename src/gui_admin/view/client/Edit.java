package gui_admin.view.client;

import entite.Client;
import gui_util.GenericEdit;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Edit extends GenericEdit<Client> {
    private GridBagConstraints gbc = new GridBagConstraints();
    private JTextField nom = new JTextField();
    private JTextField prenom = new JTextField();
    private JTextField dateNaissance = new JTextField();
    private JTextField email = new JTextField();

    public Edit(Client client) {
        super(client);

        this.setTitle("Client");
        JLabel nomLabel = new JLabel("Nom :");
        JLabel prenomLabel = new JLabel("Prénom :");
        JLabel dateNaissanceLabel = new JLabel("Date de naissance :");
        JLabel emailLabel = new JLabel("Email :");

        gbc.insets = new Insets(25, 20, 20, 20);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        this.form.add(nomLabel, gbc);

        gbc.gridx = 1;
        this.form.add(nom, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.form.add(prenomLabel, gbc);

        gbc.gridx = 1;
        this.form.add(prenom, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        this.form.add(dateNaissanceLabel, gbc);

        gbc.gridx = 1;
        this.form.add(dateNaissance, gbc);
        dateNaissance.setToolTipText("Format requis : yyyy-MM-dd (ex. 2023-10-15)");

        gbc.gridx = 0;
        gbc.gridy = 3;
        this.form.add(emailLabel, gbc);

        gbc.gridx = 1;
        this.form.add(email, gbc);

        Dimension fieldSize = new Dimension(200, 25);
        nom.setPreferredSize(fieldSize);
        prenom.setPreferredSize(fieldSize);
        dateNaissance.setPreferredSize(fieldSize);
        email.setPreferredSize(fieldSize);

        this.form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    @Override
    public void initEntity() {
        try {
            if (nom.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Le nom est requis !");
                throw new IllegalArgumentException("Nom vide");
            }
            if (prenom.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Le prénom est requis !");
                throw new IllegalArgumentException("Prénom vide");
            }
            if (email.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "L'email est requis !");
                throw new IllegalArgumentException("Email vide");
            }
            if (dateNaissance.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "La date de naissance est requise !");
                throw new IllegalArgumentException("Date de naissance vide");
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            this.entity.setNom(nom.getText());
            this.entity.setPrenom(prenom.getText());
            this.entity.setEmail(email.getText());
            try {
                this.entity.setDateNaissance(LocalDate.parse(dateNaissance.getText(), formatter));
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this, "Format de date invalide ! Utilisez yyyy-MM-dd (ex. 2023-10-15).");
                throw e;
            }
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la validation des données : " + e.getMessage());
        }
    }

    @Override
    public void initForm() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        nom.setText(this.entity.getNom() != null ? this.entity.getNom() : "");
        prenom.setText(this.entity.getPrenom() != null ? this.entity.getPrenom() : "");
        dateNaissance.setText(this.entity.getDateNaissance() != null ? this.entity.getDateNaissance().format(formatter) : "");
        email.setText(this.entity.getEmail() != null ? this.entity.getEmail() : "");
    }
}
