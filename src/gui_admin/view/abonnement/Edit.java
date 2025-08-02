package gui_admin.view.abonnement;

import entite.Abonnement;
import entite.Membre;
import entite.Paiement;
import entite.TypeAbonnement;
import gui_util.GenericEdit;
import service.MembreService;
import service.PaiementService;
import service.TypeAbonnementService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Edit extends GenericEdit<Abonnement> {

    private GridBagConstraints gbc = new GridBagConstraints();

    private JTextField dateDebut = new JTextField();
    private JTextField dateFin = new JTextField();
    private JComboBox<TypeAbonnement> typeBox = new JComboBox<>();
    private JComboBox<Paiement> paiementBox = new JComboBox<>();
    private JComboBox<Membre> membreBox = new JComboBox<>();

    public Edit(Abonnement abonnement) {
        super(abonnement);

        this.setTitle("Abonnement");
        JLabel dateDebutLabel = new JLabel("Date de début :");
        JLabel dateFinLabel = new JLabel("Date de fin :");
        JLabel typeLabel = new JLabel("Type d’abonnement :");
        JLabel paiementLabel = new JLabel("Paiement :");
        JLabel membreLabel = new JLabel("Membre :");

        gbc.insets = new Insets(15, 20, 10, 20);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(dateDebutLabel, gbc);
        gbc.gridx = 1;
        form.add(dateDebut, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(dateFinLabel, gbc);
        gbc.gridx = 1;
        form.add(dateFin, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(typeLabel, gbc);
        gbc.gridx = 1;
        loadTypes();
        form.add(typeBox, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        form.add(paiementLabel, gbc);
        gbc.gridx = 1;
        loadPaiements();
        form.add(paiementBox, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        form.add(membreLabel, gbc);
        gbc.gridx = 1;
        loadMembres();
        form.add(membreBox, gbc);

        Dimension fieldSize = new Dimension(200, 25);
        dateDebut.setPreferredSize(fieldSize);
        dateFin.setPreferredSize(fieldSize);
        typeBox.setPreferredSize(fieldSize);
        paiementBox.setPreferredSize(fieldSize);
        membreBox.setPreferredSize(fieldSize);

        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    private void loadTypes() {
        TypeAbonnementService service = new TypeAbonnementService();
        for (TypeAbonnement t : service.listerTous()) {
            typeBox.addItem(t);
        }
    }

    private void loadPaiements() {
        PaiementService service = new PaiementService();
        for (Paiement p : service.listerTous()) {
            paiementBox.addItem(p);
        }
    }

    private void loadMembres() {
        MembreService service = new MembreService();
        for (Membre m : service.listerTous()) {
            membreBox.addItem(m);
        }
    }

    @Override
    public void initEntity() {
        try {
            if (dateDebut.getText().isEmpty() || dateFin.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Les dates sont obligatoires.");
                throw new IllegalArgumentException("Dates vides");
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            entity.setDateDebut(LocalDate.parse(dateDebut.getText(), formatter));
            entity.setDateFin(LocalDate.parse(dateFin.getText(), formatter));
            entity.setType((TypeAbonnement) typeBox.getSelectedItem());
            entity.setPaiement((Paiement) paiementBox.getSelectedItem());
            entity.setMembre((Membre) membreBox.getSelectedItem());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur dans le formulaire : " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initForm() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        if (entity.getDateDebut() != null)
            dateDebut.setText(entity.getDateDebut().format(formatter));
        if (entity.getDateFin() != null)
            dateFin.setText(entity.getDateFin().format(formatter));

        typeBox.setSelectedItem(entity.getType());
        paiementBox.setSelectedItem(entity.getPaiement());
        membreBox.setSelectedItem(entity.getMembre());
    }
}

