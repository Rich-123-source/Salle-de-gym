package gui_admin.view.demandes_inscription;

import entite.Client;
import entite.DemandeInscription;
import gui_util.GenericEdit;
import service.ClientService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Edit extends GenericEdit<DemandeInscription> {

    private GridBagConstraints gbc = new GridBagConstraints();
    private JTextField dateDeDemande = new JTextField();
    private JTextField dateDeTraitement = new JTextField();
    private JComboBox<Client> clientCombo = new JComboBox<>();

    public Edit(DemandeInscription demande) {
        super(demande);

        this.setTitle("Demande d'inscription");
        JLabel dateDeDemandeLabel = new JLabel("Date de la demande :");
        JLabel dateDeTraitementLabel = new JLabel("Date de traitement :");
        JLabel clientLabel = new JLabel("Client :");

        gbc.insets = new Insets(15, 20, 10, 20);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(dateDeDemandeLabel, gbc);
        gbc.gridx = 1;
        form.add(dateDeDemande, gbc);
        dateDeDemande.setToolTipText("Format : yyyy-MM-dd");

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(dateDeTraitementLabel, gbc);
        gbc.gridx = 1;
        form.add(dateDeTraitement, gbc);
        dateDeTraitement.setToolTipText("Format : yyyy-MM-dd");

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(clientLabel, gbc);
        gbc.gridx = 1;
        loadClients();
        form.add(clientCombo, gbc);

        Dimension size = new Dimension(200, 25);
        dateDeDemande.setPreferredSize(size);
        dateDeTraitement.setPreferredSize(size);
        clientCombo.setPreferredSize(size);

        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    private void loadClients() {
        ClientService service = new ClientService();
        for (Client client : service.listerTous()) {
            clientCombo.addItem(client);
        }
    }

    @Override
    public void initEntity() {
        try {
            if (dateDeDemande.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Date de demande requise !");
                throw new IllegalArgumentException("Date de demande vide");
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate dateDemande = LocalDate.parse(dateDeDemande.getText().trim(), formatter);
            entity.setDateDeDemande(dateDemande);

            if (!dateDeTraitement.getText().trim().isEmpty()) {
                LocalDate dateTraitement = LocalDate.parse(dateDeTraitement.getText().trim(), formatter);
                entity.setDateDeTraitement(dateTraitement);
            }

            Client client = (Client) clientCombo.getSelectedItem();
            if (client == null) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un client !");
                throw new IllegalArgumentException("Client non sélectionné");
            }

            entity.setClient(client);

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Format de date invalide. Utilisez yyyy-MM-dd.");
            throw new RuntimeException("Erreur de parsing date", e);
        }
    }

    @Override
    public void initForm() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        if (entity.getDateDeDemande() != null)
            dateDeDemande.setText(entity.getDateDeDemande().format(formatter));
        if (entity.getDateDeTraitement() != null)
            dateDeTraitement.setText(entity.getDateDeTraitement().format(formatter));
        if (entity.getClient() != null)
            clientCombo.setSelectedItem(entity.getClient());
    }
}
