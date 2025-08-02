package gui_admin.view.salle;

import entite.Salle;
import gui_util.GenericEdit;

import javax.swing.*;
import java.awt.*;

public class Edit extends GenericEdit<Salle> {

    private GridBagConstraints gbc = new GridBagConstraints();
    private JTextField libelleField = new JTextField();
    private JTextField descriptionField = new JTextField();

    public Edit(Salle salle) {
        super(salle);

        this.setTitle("Salle");
        JLabel libelleLabel = new JLabel("Libellé :");
        JLabel descriptionLabel = new JLabel("Description :");

        // Marges entre composants
        gbc.insets = new Insets(25, 20, 20, 20);
        // Alignement des composants
        gbc.anchor = GridBagConstraints.WEST;

        // Ligne 0 : Libellé
        gbc.gridx = 0;
        gbc.gridy = 0;
        this.form.add(libelleLabel, gbc);

        gbc.gridx = 1;
        this.form.add(libelleField, gbc);

        // Ligne 1 : Description
        gbc.gridx = 0;
        gbc.gridy = 1;
        this.form.add(descriptionLabel, gbc);

        gbc.gridx = 1;
        this.form.add(descriptionField, gbc);

        // Taille des champs
        Dimension fieldSize = new Dimension(200, 25);
        libelleField.setPreferredSize(fieldSize);
        descriptionField.setPreferredSize(fieldSize);

        // Bordure du formulaire
        this.form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    @Override
    public void initEntity() {
        this.entity.setLibelle(libelleField.getText());
        this.entity.setDescription(descriptionField.getText());
    }

    @Override
    public void initForm() {
        libelleField.setText(this.entity.getLibelle());
        descriptionField.setText(this.entity.getDescription());
    }
}
