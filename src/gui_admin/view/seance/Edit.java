package gui_admin.view.seance;

import entite.Membre;
import entite.Salle;
import entite.Seance;
import gui_util.GenericEdit;
import service.MembreService;
import service.SalleService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Edit extends GenericEdit<Seance> {

    private GridBagConstraints gbc = new GridBagConstraints();
    private JTextField dateDebut = new JTextField();
    private JTextField dateFin = new JTextField();
    private JComboBox<Salle> salleCombo = new JComboBox<>();
    private JComboBox<Membre> membreCombo = new JComboBox<>();

    public Edit(Seance seance) {
        super(seance);

        this.setTitle("Séance");
        JLabel dateDebutLabel = new JLabel("Date début :");
        JLabel dateFinLabel = new JLabel("Date fin :");
        JLabel salleLabel = new JLabel("Salle :");
        JLabel membreLabel = new JLabel("Membre :");

        gbc.insets = new Insets(15, 20, 10, 20);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(dateDebutLabel, gbc);
        gbc.gridx = 1;
        form.add(dateDebut, gbc);
        dateDebut.setToolTipText("Format : yyyy-MM-dd");

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(dateFinLabel, gbc);
        gbc.gridx = 1;
        form.add(dateFin, gbc);
        dateFin.setToolTipText("Format : yyyy-MM-dd");

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(salleLabel, gbc);
        gbc.gridx = 1;
        loadSalles();
        form.add(salleCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        form.add(membreLabel, gbc);
        gbc.gridx = 1;
        loadMembres();
        form.add(membreCombo, gbc);

        Dimension size = new Dimension(200, 25);
        dateDebut.setPreferredSize(size);
        dateFin.setPreferredSize(size);
        salleCombo.setPreferredSize(size);
        membreCombo.setPreferredSize(size);

        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    private void loadSalles() {
        SalleService service = new SalleService();
        for (Salle s : service.listerTous()) {
            salleCombo.addItem(s);
        }
    }

    private void loadMembres() {
        MembreService service = new MembreService();
        for (Membre m : service.listerTous()) {
            membreCombo.addItem(m);
        }
    }

    @Override
    public void initEntity() {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            if (dateDebut.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Date début requise !");
            }
            if (dateFin.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Date fin requise !");
            }

            entity.setDateDebut(LocalDate.parse(dateDebut.getText(), formatter));
            entity.setDateFin(LocalDate.parse(dateFin.getText(), formatter));

            Salle salle = (Salle) salleCombo.getSelectedItem();
            if (salle == null) throw new IllegalArgumentException("Salle non sélectionnée");
            entity.setSalle(salle);

            Membre membre = (Membre) membreCombo.getSelectedItem();
            if (membre == null) throw new IllegalArgumentException("Membre non sélectionné");
            entity.setMembre(membre);

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Date invalide ! Format attendu : yyyy-MM-dd");
            throw new RuntimeException("Erreur de date", e);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            throw new RuntimeException("Erreur dans le formulaire", e);
        }
    }

    @Override
    public void initForm() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        if (entity.getDateDebut() != null)
            dateDebut.setText(entity.getDateDebut().format(formatter));
        if (entity.getDateFin() != null)
            dateFin.setText(entity.getDateFin().format(formatter));
        if (entity.getSalle() != null)
            salleCombo.setSelectedItem(entity.getSalle());
        if (entity.getMembre() != null)
            membreCombo.setSelectedItem(entity.getMembre());
    }
}
