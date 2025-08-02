package gui_admin.view.abonnement;

import entite.Abonnement;
import gui_util.GenericPanel;

import javax.swing.*;
import java.util.List;

public class AbonnementPanel extends GenericPanel<Abonnement> {
    public AbonnementPanel() {
        super(new String[]{"ID", "Debut", "Fin", "Type abonnement", "Paiement", "Membre", "État"});
        // Le GenericPanel gère déjà l'affichage des boutons et du tableau
        // Il n'est pas nécessaire de réajouter le layout ou les composants ici
    }


    @Override
    public void updateTable(List<Abonnement> list) {
        model.setRowCount(0);
        java.time.LocalDate today = java.time.LocalDate.now();
        for (Abonnement s : list) {
            String typeCode = s.getType() != null ? s.getType().getCode() : "—";
            String paiementId = s.getPaiement() != null ? String.valueOf(s.getPaiement().getId()) : "—";
            String membreId = s.getMembre() != null ? String.valueOf(s.getMembre().getId()) : "—";
            String etat = (s.getDateFin() != null && !today.isAfter(s.getDateFin())) ? "ACTIF" : "EXPIRE";
            model.addRow(new Object[]{
                    s.getId(),
                    s.getDateDebut(),
                    s.getDateFin(),
                    typeCode,
                    paiementId,
                    membreId,
                    etat
            });
        }
    }


    @Override
    public Abonnement getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Integer id = (Integer) model.getValueAt(row, 0);
        Abonnement s = new Abonnement();
        s.setId(id);
        return s;
    }
}
