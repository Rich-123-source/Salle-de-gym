package gui_admin.view.ticket;

import entite.Client;
import entite.Ticket;
import gui_util.GenericEdit;
import service.ClientService;

import javax.swing.*;
import java.awt.*;

public class Edit extends GenericEdit<Ticket> {

    private GridBagConstraints gbc = new GridBagConstraints();
    private JTextField nombreSeancesField = new JTextField();
    private JTextField montantField = new JTextField();
    private JComboBox<Client> clientCombo = new JComboBox<>();

    public Edit(Ticket ticket) {
        super(ticket);

        this.setTitle("Ticket");
        JLabel seancesLabel = new JLabel("Nombre de séances :");
        JLabel montantLabel = new JLabel("Montant :");
        JLabel clientLabel = new JLabel("Client :");

        gbc.insets = new Insets(15, 20, 10, 20);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(seancesLabel, gbc);
        gbc.gridx = 1;
        form.add(nombreSeancesField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(montantLabel, gbc);
        gbc.gridx = 1;
        form.add(montantField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(clientLabel, gbc);
        gbc.gridx = 1;
        loadClients();
        form.add(clientCombo, gbc);

        Dimension fieldSize = new Dimension(200, 25);
        nombreSeancesField.setPreferredSize(fieldSize);
        montantField.setPreferredSize(fieldSize);
        clientCombo.setPreferredSize(fieldSize);

        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    private void loadClients() {
        ClientService service = new ClientService();
        for (Client c : service.listerTous()) {
            clientCombo.addItem(c);
        }
    }

    @Override
    public void initEntity() {
        try {
            if (nombreSeancesField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Le nombre de séances est requis !");
            }
            if (montantField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Le montant est requis !");
            }
            if (clientCombo.getSelectedItem() == null) {
                throw new IllegalArgumentException("Un client doit être sélectionné !");
            }

            entity.setNombreDeSeances(Integer.parseInt(nombreSeancesField.getText().trim()));
            entity.setMontant(Integer.parseInt(montantField.getText().trim()));
            entity.setClient((Client) clientCombo.getSelectedItem());

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Le nombre de séances et le montant doivent être des nombres !");
            throw new RuntimeException("Erreur de saisie numérique", e);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            throw new RuntimeException("Erreur dans le formulaire", e);
        }
    }

    @Override
    public void initForm() {
        if (entity.getNombreDeSeances() != 0) {
            nombreSeancesField.setText(String.valueOf(entity.getNombreDeSeances()));
        }
        if (entity.getMontant() != 0) {
            montantField.setText(String.valueOf(entity.getMontant()));
        }
        if (entity.getClient() != null) {
            clientCombo.setSelectedItem(entity.getClient());
        }
    }
}
