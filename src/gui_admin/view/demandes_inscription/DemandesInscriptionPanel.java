package gui_admin.view.demandes_inscription;

import entite.DemandeInscription;
import gui_util.GenericPanel;

import javax.swing.*;
import java.util.List;

public class DemandesInscriptionPanel extends GenericPanel<DemandeInscription> {
    private JButton validerButton;

    public DemandesInscriptionPanel() {
        super(new String[]{"ID", "Date de demande", "Date de traitment", "Client",});
        validerButton = new JButton("Valider");
        // Ajout du bouton Valider au panneau de boutons existant
        JPanel buttonPanel = (JPanel) getComponent(1); // Le panel de boutons est le 2ème composant
        buttonPanel.add(validerButton);
        validerButton.addActionListener(e -> {
            DemandeInscription selected = getSelectedItem();
            if (selected != null) {
                entite.DemandeInscription demande = new service.DemandeInscriptionService().trouver(selected.getId());
                if (demande != null && demande.getDateDeTraitement() == null) {
                    entite.Client client = demande.getClient() != null ? new service.ClientService().trouver(demande.getClient().getId()) : null;
                    if (client == null) {
                        JOptionPane.showMessageDialog(this, "Erreur : le client associé à la demande est introuvable ou null.", "Erreur", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    // Vérifier si le client est déjà membre
                    entite.Membre membreExistant = new service.MembreService().findByClient(client);
                    if (membreExistant != null) {
                        JOptionPane.showMessageDialog(this, "Ce client est déjà membre.", "Erreur", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    demande.setDateDeTraitement(java.time.LocalDate.now());
                    new service.DemandeInscriptionService().modifier(demande);
                    entite.Membre membre = new entite.Membre();
                    membre.setClient(client);
                    membre.setDateInscription(java.time.LocalDate.now());
                    new service.MembreService().ajouter(membre);
                    JOptionPane.showMessageDialog(this, "Inscription validée et client devenu membre !", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    updateTable(new service.DemandeInscriptionService().listerTous());
                } else {
                    JOptionPane.showMessageDialog(this, "Cette demande est déjà traitée ou introuvable.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    @Override
    public void updateTable(List<DemandeInscription> list) {
        model.setRowCount(0);
        for (DemandeInscription s : list) {
            Integer clientId = (s.getClient() != null) ? s.getClient().getId() : null;
            String traitement = (s.getDateDeTraitement() != null)
                    ? s.getDateDeTraitement().toString()
                    : "Non traité";
            model.addRow(new Object[]{
                    s.getId(),
                    s.getDateDeDemande(),
                    traitement,
                    clientId != null ? clientId : "—"
            });
        }
    }

    @Override
    public DemandeInscription getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Integer id = (Integer) model.getValueAt(row, 0);
        DemandeInscription s = new DemandeInscription();
        s.setId(id);
        return s;
    }
}
