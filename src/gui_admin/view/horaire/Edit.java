package gui_admin.view.horaire;

import entite.Horaire;
import entite.Salle;
import gui_util.GenericEdit;
import service.SalleService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Edit extends GenericEdit<Horaire> {

    private GridBagConstraints gbc = new GridBagConstraints();
    private JTextField debutField = new JTextField();
    private JTextField finField = new JTextField();
    private JComboBox<Salle> salleCombo = new JComboBox<>();

    public Edit(Horaire horaire) {
        super(horaire);

        this.setTitle("Horaire");
        JLabel debutLabel = new JLabel("Date début :");
        JLabel finLabel = new JLabel("Date fin :");
        JLabel salleLabel = new JLabel("Salle :");

        gbc.insets = new Insets(15, 20, 10, 20);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        this.form.add(debutLabel, gbc);
        gbc.gridx = 1;
        this.form.add(debutField, gbc);
        debutField.setToolTipText("Format : yyyy-MM-dd");

        gbc.gridx = 0; gbc.gridy = 1;
        this.form.add(finLabel, gbc);
        gbc.gridx = 1;
        this.form.add(finField, gbc);
        finField.setToolTipText("Format : yyyy-MM-dd");

        gbc.gridx = 0; gbc.gridy = 2;
        this.form.add(salleLabel, gbc);
        gbc.gridx = 1;
        loadSalles();
        this.form.add(salleCombo, gbc);

        Dimension fieldSize = new Dimension(200, 25);
        debutField.setPreferredSize(fieldSize);
        finField.setPreferredSize(fieldSize);
        salleCombo.setPreferredSize(fieldSize);

        this.form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    private void loadSalles() {
        SalleService service = new SalleService();
        for (Salle salle : service.listerTous()) {
            salleCombo.addItem(salle);
        }
    }

    @Override
    public void initForm() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        if (this.entity.getDebut() != null)
            debutField.setText(this.entity.getDebut().format(formatter));

        if (this.entity.getFin() != null)
            finField.setText(this.entity.getFin().format(formatter));

        salleCombo.setSelectedItem(this.entity.getSalle());
    }

    @Override
    public void initEntity() {
        try {
            if (debutField.getText().trim().isEmpty() || finField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Toutes les dates sont requises !");
                throw new IllegalArgumentException("Champs date vides");
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate debut = LocalDate.parse(debutField.getText().trim(), formatter);
            LocalDate fin = LocalDate.parse(finField.getText().trim(), formatter);

            Salle salle = (Salle) salleCombo.getSelectedItem();
            if (salle == null) {
                JOptionPane.showMessageDialog(this, "Veuillez choisir une salle !");
                throw new IllegalArgumentException("Salle non sélectionnée");
            }

            this.entity.setDebut(debut);
            this.entity.setFin(fin);
            this.entity.setSalle(salle);

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Format de date invalide (yyyy-MM-dd)");
            throw new RuntimeException("Erreur de date", e);
        }
    }
}

