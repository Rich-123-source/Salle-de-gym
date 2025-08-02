package gui_admin.view.seance;

import entite.Salle;
import entite.Seance;
import gui_util.GenericPanel;

import java.util.List;

public class SeancePanel extends GenericPanel<Seance> {
    public SeancePanel() {
        super(new String[]{"ID", "Date debut", "Date fin", "Salle", "Membre", "Horaire"});
    }

    @Override
    public void updateTable(List<Seance> list) {
        model.setRowCount(0);

        for (Seance s : list) {
            String salleInfo = (s.getSalle() != null)
                    ? "Salle #" + s.getSalle().getId()
                    : "—";

            String membreInfo = (s.getMembre() != null)
                    ? "Membre #" + s.getMembre().getId()
                    : "—";

            model.addRow(new Object[]{
                    s.getId(),
                    s.getDateDebut(),
                    s.getDateFin(),
                    salleInfo,
                    membreInfo
            });
        }
    }


    @Override
    public Seance getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Integer id = (Integer) model.getValueAt(row, 0);
        Seance s = new Seance();
        s.setId(id);
        return s;
    }
}
