package gui_admin.view.moyens_paiement;

import entite.MoyenDePaiement;
import gui_util.GenericEdit;

import javax.swing.*;
import java.awt.*;

public class Edit extends GenericEdit<MoyenDePaiement> {
    private GridBagConstraints gbc = new GridBagConstraints();
    private JTextField codeField = new JTextField();
    private JTextField libelleField = new JTextField();

    public Edit(MoyenDePaiement moyen) {
        super(moyen);

        this.setTitle("Moyen de Paiement");
        JLabel codeLabel = new JLabel("Code :");
        JLabel libelleLabel = new JLabel("Libellé :");

        gbc.insets = new Insets(25, 20, 20, 20);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        this.form.add(codeLabel, gbc);

        gbc.gridx = 1;
        codeField.setPreferredSize(new Dimension(200, 25));
        this.form.add(codeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.form.add(libelleLabel, gbc);

        gbc.gridx = 1;
        libelleField.setPreferredSize(new Dimension(200, 25));
        this.form.add(libelleField, gbc);

        this.form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    @Override
    public void initForm() {
        if (this.entity.getCode() != null)
            codeField.setText(this.entity.getCode());
        libelleField.setText(this.entity.getLibelle());
    }

    @Override
    public void initEntity() {
        String code = codeField.getText().trim();
        String libelle = libelleField.getText().trim();

        if (code.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le code est requis !");
            throw new IllegalArgumentException("Code vide");
        }

        if (libelle.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le libellé est requis !");
            throw new IllegalArgumentException("Libellé vide");
        }

        this.entity.setCode(code);
        this.entity.setLibelle(libelle);
    }
}
