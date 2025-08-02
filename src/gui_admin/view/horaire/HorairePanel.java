package gui_admin.view.horaire;

import entite.Client;
import entite.Horaire;
import entite.Salle;
import gui_util.GenericPanel;

import java.util.List;

public class HorairePanel extends GenericPanel<Horaire> {
    public HorairePanel() {
        super(new String[]{"ID", "Debut", "Fin", "Salle"});
    }

    @Override
    public void updateTable(List<Horaire> list) {
        model.setRowCount(0);

        for (Horaire s : list) {
            Salle salle = s.getSalle();
            String salleInfo = (salle != null) ? "Salle #" + salle.getId() : " - " ;

            model.addRow(new Object[]{
                    s.getId(),
                    s.getDebut(),
                    s.getFin(),
                    salleInfo
            });
        }
    }


    @Override
    public Horaire getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Integer id = (Integer) model.getValueAt(row, 0);
        Horaire s = new Horaire();
        s.setId(id);
        return s;
    }
}
