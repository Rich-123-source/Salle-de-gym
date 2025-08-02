package gui_client;

import entite.Membre;
import entite.TypeAbonnement;
import entite.MoyenDePaiement;
import entite.Paiement;
import entite.Abonnement;
import service.TypeAbonnementService;
import service.MoyenDePaiementService;
import service.PaiementService;
import service.AbonnementService;

import javax.swing.*;
import java.awt.*;

public class FormulaireSouscriptionPanel extends JPanel {
    private JComboBox<String> typeCombo;
    private JComboBox<String> moyenCombo;
    private JTextField montantField;
    private JButton validerBtn;
    private Membre membre;
    private Runnable onSouscription;

    public FormulaireSouscriptionPanel(Membre membre, Runnable onSouscription) {
        this.membre = membre;
        this.onSouscription = onSouscription;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(new JLabel("Type d'abonnement :"));
        typeCombo = new JComboBox<>();
        for (TypeAbonnement t : new TypeAbonnementService().listerTous()) {
            typeCombo.addItem(t.getLibelle());
        }
        add(typeCombo);
        add(Box.createVerticalStrut(10));
        add(new JLabel("Moyen de paiement :"));
        moyenCombo = new JComboBox<>();
        for (MoyenDePaiement m : new MoyenDePaiementService().listerTous()) {
            moyenCombo.addItem(m.getLibelle());
        }
        add(moyenCombo);
        add(Box.createVerticalStrut(10));
        add(new JLabel("Montant :"));
        montantField = new JTextField(10);
        add(montantField);
        add(Box.createVerticalStrut(20));
        validerBtn = new JButton("Valider");
        add(validerBtn);
        validerBtn.addActionListener(e -> validerSouscription());
    }

    private void validerSouscription() {
        String typeLibelle = (String) typeCombo.getSelectedItem();
        String moyenLibelle = (String) moyenCombo.getSelectedItem();
        String montantText = montantField.getText().trim();
        if (typeLibelle == null || moyenLibelle == null || montantText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tous les champs sont obligatoires.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        double montant;
        try {
            montant = Double.parseDouble(montantText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Montant invalide.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        TypeAbonnement type = new TypeAbonnementService().listerTous().stream().filter(t -> t.getLibelle().equals(typeLibelle)).findFirst().orElse(null);
        MoyenDePaiement moyen = new MoyenDePaiementService().listerTous().stream().filter(m -> m.getLibelle().equals(moyenLibelle)).findFirst().orElse(null);
        if (type == null || moyen == null) {
            JOptionPane.showMessageDialog(this, "Type ou moyen de paiement introuvable.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Paiement paiement = new Paiement();
        paiement.setDateDePaiement(java.time.LocalDate.now());
        paiement.setMontant((int) montant);
        paiement.setMoyen(moyen);
        new PaiementService().ajouter(paiement);
        Abonnement abo = new Abonnement();
        abo.setType(type);
        abo.setDateDebut(java.time.LocalDate.now());
        if (typeLibelle.toLowerCase().contains("mensuel")) {
            abo.setDateFin(java.time.LocalDate.now().plusMonths(1));
        } else if (typeLibelle.toLowerCase().contains("hebdo")) {
            abo.setDateFin(java.time.LocalDate.now().plusWeeks(1));
        } else if (typeLibelle.toLowerCase().contains("semestre")) {
            abo.setDateFin(java.time.LocalDate.now().plusMonths(6));
        } else if (typeLibelle.toLowerCase().contains("an")) {
            abo.setDateFin(java.time.LocalDate.now().plusYears(1));
        } else {
            abo.setDateFin(java.time.LocalDate.now().plusMonths(1));
        }
        abo.setPaiement(paiement);
        abo.setMembre(membre);
        new AbonnementService().ajouter(abo);
        membre.getAbonnements().add(abo);
        JOptionPane.showMessageDialog(this, "Abonnement souscrit avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
        if (onSouscription != null) onSouscription.run();
        SwingUtilities.getWindowAncestor(this).dispose();
    }
}

