package gui_admin.view.equipement;

import entite.Client;
import entite.Equipement;
import gui_util.GenericPanel;

import java.util.List;

public class EquipementPanel extends GenericPanel<Equipement> {
    public EquipementPanel() {
        super(new String[]{"ID", "Libelle", "Description", "Salle"});
    }

    @Override
    public void updateTable(List<Equipement> list) {
        model.setRowCount(0);
        for (Equipement s : list) {
            String salleLabel = (s.getSalle() != null)
                    ? "Salle #" + s.getSalle().getId()
                    : "Aucune salle";
            model.addRow(new Object[]{
                    s.getId(),
                    s.getLibelle(),
                    s.getDescription(),
                    salleLabel
            });
        }
    }


    @Override
    public Equipement getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Integer id = (Integer) model.getValueAt(row, 0);
        Equipement s = new Equipement();
        s.setId(id);
        return s;
    }
}

