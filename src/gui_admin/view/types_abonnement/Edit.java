package gui_admin.view.types_abonnement;

import entite.TypeAbonnement;
import gui_util.GenericEdit;

import javax.swing.*;
import java.awt.*;

public class Edit extends GenericEdit<TypeAbonnement> {

    private JTextField code = new JTextField();
    private JTextField libelle = new JTextField();
    private JTextField montant = new JTextField();
    private GridBagConstraints gbc = new GridBagConstraints();

    public Edit(TypeAbonnement entite) {
        super(entite);

        this.setTitle("Type Abonnement-----");
        this.form.setLayout(new GridBagLayout());

        // Labels
        JLabel codeLabel = new JLabel("Code :");
        JLabel libelleLabel = new JLabel("Libellé :");
        JLabel montantLabel = new JLabel("Montant :");

        // Marges et alignement
        gbc.insets = new Insets(25, 20, 20, 20);
        gbc.anchor = GridBagConstraints.WEST;

        // Ligne 0 : Code
        gbc.gridx = 0;
        gbc.gridy = 0;
        this.form.add(codeLabel, gbc);
        gbc.gridx = 1;
        this.form.add(code, gbc);

        // Ligne 1 : Libellé
        gbc.gridx = 0;
        gbc.gridy = 1;
        this.form.add(libelleLabel, gbc);
        gbc.gridx = 1;
        this.form.add(libelle, gbc);

        // Ligne 2 : Montant
        gbc.gridx = 0;
        gbc.gridy = 2;
        this.form.add(montantLabel, gbc);
        gbc.gridx = 1;
        this.form.add(montant, gbc);

        // Tailles préférées
        Dimension fieldSize = new Dimension(200, 25);
        code.setPreferredSize(fieldSize);
        libelle.setPreferredSize(fieldSize);
        montant.setPreferredSize(fieldSize);

        // Bordure
        this.form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    @Override
    public void initEntity() {
        this.entity.setCode(code.getText());
        this.entity.setLibelle(libelle.getText());

        try {
            this.entity.setMontant(Integer.parseInt(montant.getText()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Montant invalide ! Veuillez entrer un nombre.");
            this.entity.setMontant(0); // Valeur de secours
        }
    }

    @Override
    public void initForm() {
        code.setText(this.entity.getCode());
        libelle.setText(this.entity.getLibelle());
        montant.setText(String.valueOf(this.entity.getMontant()));
    }
}
