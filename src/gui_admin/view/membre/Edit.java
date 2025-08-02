package gui_admin.view.membre;

import entite.Client;
import entite.Membre;
import gui_util.GenericEdit;
import service.ClientService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Edit extends GenericEdit<Membre> {
    private GridBagConstraints gbc = new GridBagConstraints();
    private JTextField dateInscription = new JTextField();
    private JComboBox<Client> clients = new JComboBox<>();

    public Edit(Membre membre) {
        super(membre);

        this.setTitle("Membre");
        JLabel dateInscriptionLabel = new JLabel("Date d'inscription :");
        JLabel clientLabel = new JLabel("Client :");

        gbc.insets = new Insets(25, 20, 20, 20);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        this.form.add(dateInscriptionLabel, gbc);

        gbc.gridx = 1;
        this.form.add(dateInscription, gbc);
        dateInscription.setToolTipText("Format requis : yyyy-MM-dd (ex. 2023-10-15)");

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.form.add(clientLabel, gbc);

        gbc.gridx = 1;
        this.loadClients();
        this.form.add(clients, gbc);

        Dimension fieldSize = new Dimension(200, 25);
        dateInscription.setPreferredSize(fieldSize);
        clients.setPreferredSize(fieldSize);

        this.form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    private void loadClients() {
        ClientService clientService = new ClientService();
        for (Client client : clientService.listerTous()) {
            clients.addItem(client);
        }
    }

    @Override
    public void initEntity() {
        try {
            if (dateInscription.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "La date d'inscription est requise !");
                throw new IllegalArgumentException("Date d'inscription vide");
            }
            if (clients.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Un client doit être sélectionné !");
                throw new IllegalArgumentException("Client non sélectionné");
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            this.entity.setDateInscription(LocalDate.parse(dateInscription.getText(), formatter));
            this.entity.setClient((Client) clients.getSelectedItem());
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Format de date invalide ! Utilisez yyyy-MM-dd (ex. 2023-10-15).");
            throw new RuntimeException("Erreur de format de date", e);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la validation des données : " + e.getMessage());
        }
    }

    @Override
    public void initForm() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        dateInscription.setText(this.entity.getDateInscription() != null ? this.entity.getDateInscription().format(formatter) : "");
        clients.setSelectedItem(this.entity.getClient());
    }
}