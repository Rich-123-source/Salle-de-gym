package gui_admin.view.membre;

import entite.Client;
import entite.Membre;
import gui_util.GenericPanel;

import java.util.List;

public class MembrePanel extends GenericPanel<Membre> {
    public MembrePanel() {
        super(new String[]{"ID", "Date inscription", "Client", "Abonnement","Seance",});
    }

    @Override
    public void updateTable(List<Membre> list) {
        model.setRowCount(0);

        for (Membre s : list) {
            Integer clientId = (s.getClient() != null) ? s.getClient().getId() : null;

            Integer aboId = (!s.getAbonnements().isEmpty() && s.getAbonnements().get(0) != null)
                    ? s.getAbonnements().get(0).getId()
                    : null;

            Integer seanceId = (!s.getSeances().isEmpty() && s.getSeances().get(0) != null)
                    ? s.getSeances().get(0).getId()
                    : null;

            model.addRow(new Object[]{
                    s.getId(),
                    s.getDateInscription(),
                    clientId != null ? clientId : "—",
                    aboId != null ? aboId : "—",
                    seanceId != null ? seanceId : "—"
            });
        }
    }


    @Override
    public Membre getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Integer id = (Integer) model.getValueAt(row, 0);
        Membre s = new Membre();
        s.setId(id);
        return s;
    }
}

