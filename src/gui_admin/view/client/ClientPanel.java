package gui_admin.view.client;

import entite.Client;
import gui_util.GenericPanel;

import java.util.List;

public class ClientPanel extends GenericPanel<Client> {
    public ClientPanel() {
        super(new String[]{"ID", "Nom", "Prenom", "Date naissance", "email", "Membre", "Demande inscription","Ticket",});
    }

    @Override
    public void updateTable(List<Client> list) {
        model.setRowCount(0);
        for (Client s : list) {
            Integer membreId = (s.getMembre() != null) ? s.getMembre().getId() : null;
            Integer demandeId = (s.getDemandeInscription() != null) ? s.getDemandeInscription().getId() : null;

            model.addRow(new Object[]{
                    s.getId(),
                    s.getNom(),
                    s.getPrenom(),
                    s.getDateNaissance(),
                    s.getEmail(),
                    membreId != null ? membreId : "—",
                    demandeId != null ? demandeId : "—",
                    s.getTickets() != null ? s.getTickets().size() + " ticket(s)" : "—"
            });
        }
    }

    @Override
    public Client getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Integer id = (Integer) model.getValueAt(row, 0);
        Client s = new Client();
        s.setId(id);
        return s;
    }
}
