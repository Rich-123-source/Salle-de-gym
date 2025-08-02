package gui_admin.view.paiement;

import entite.Abonnement;
import entite.MoyenDePaiement;
import entite.Paiement;
import gui_util.GenericEdit;
import service.AbonnementService;
import service.MoyenDePaiementService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Edit extends GenericEdit<Paiement> {
    private GridBagConstraints gbc = new GridBagConstraints();
    private JTextField dateDePaiement = new JTextField();
    private JTextField montant = new JTextField();
    private JComboBox<MoyenDePaiement> moyensDePaiement = new JComboBox<>();
    private JComboBox<Abonnement> abonnements = new JComboBox<>();

    public Edit(Paiement paiement) {
        super(paiement);

        this.setTitle("Paiement");
        JLabel dateDePaiementLabel = new JLabel("Date de paiement :");
        JLabel montantLabel = new JLabel("Montant :");
        JLabel moyenDePaiementLabel = new JLabel("Moyen de paiement :");
        JLabel abonnementLabel = new JLabel("Abonnement :");

        gbc.insets = new Insets(25, 20, 20, 20);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        this.form.add(dateDePaiementLabel, gbc);

        gbc.gridx = 1;
        this.form.add(dateDePaiement, gbc);
        dateDePaiement.setToolTipText("Format requis : yyyy-MM-dd (ex. 2023-10-15)");

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.form.add(montantLabel, gbc);

        gbc.gridx = 1;
        this.form.add(montant, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        this.form.add(moyenDePaiementLabel, gbc);

        gbc.gridx = 1;
        this.loadMoyensDePaiement();
        this.form.add(moyensDePaiement, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        this.form.add(abonnementLabel, gbc);

        gbc.gridx = 1;
        this.loadAbonnements();
        this.form.add(abonnements, gbc);

        Dimension fieldSize = new Dimension(200, 25);
        dateDePaiement.setPreferredSize(fieldSize);
        montant.setPreferredSize(fieldSize);
        moyensDePaiement.setPreferredSize(fieldSize);
        abonnements.setPreferredSize(fieldSize);

        this.form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    private void loadMoyensDePaiement() {
        MoyenDePaiementService service = new MoyenDePaiementService();
        for (MoyenDePaiement moyen : service.listerTous()) {
            moyensDePaiement.addItem(moyen);
        }
    }

    private void loadAbonnements() {
        AbonnementService service = new AbonnementService();
        for (Abonnement abonnement : service.listerTous()) {
            abonnements.addItem(abonnement);
        }
    }

    @Override
    public void initEntity() {
        try {
            if (dateDePaiement.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "La date de paiement est requise !");
                throw new IllegalArgumentException("Date de paiement vide");
            }
            if (montant.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Le montant est requis !");
                throw new IllegalArgumentException("Montant vide");
            }
            if (moyensDePaiement.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Un moyen de paiement doit être sélectionné !");
                throw new IllegalArgumentException("Moyen de paiement non sélectionné");
            }
            if (abonnements.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Un abonnement doit être sélectionné !");
                throw new IllegalArgumentException("Abonnement non sélectionné");
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            this.entity.setDateDePaiement(LocalDate.parse(dateDePaiement.getText(), formatter));
            this.entity.setMontant(Integer.parseInt(montant.getText()));
            this.entity.setMoyen((MoyenDePaiement) moyensDePaiement.getSelectedItem());
            this.entity.setAbonnement((Abonnement) abonnements.getSelectedItem());
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Format de date invalide ! Utilisez yyyy-MM-dd (ex. 2023-10-15).");
            throw new RuntimeException("Erreur de format de date", e);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Montant invalide ! Veuillez entrer un nombre.");
            throw new RuntimeException("Erreur de format de montant", e);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la validation des données : " + e.getMessage());
        }
    }

    @Override
    public void initForm() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        dateDePaiement.setText(this.entity.getDateDePaiement() != null ? this.entity.getDateDePaiement().format(formatter) : "");
        montant.setText(String.valueOf(this.entity.getMontant()));
        moyensDePaiement.setSelectedItem(this.entity.getMoyen());
        abonnements.setSelectedItem(this.entity.getAbonnement());
    }
}