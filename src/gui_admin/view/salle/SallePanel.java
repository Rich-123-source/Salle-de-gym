package gui_admin.view.salle;

import entite.Equipement;
import entite.Salle;
import gui_util.GenericPanel;

import java.util.List;

public class SallePanel extends GenericPanel<Salle> {
    public SallePanel() {
        super(new String[]{"ID", "Libelle", "Description", "Seance", "Equipement", "Horaire"});
    }

    @Override
    public void updateTable(List<Salle> list) {
        model.setRowCount(0);

        for (Salle s : list) {
            String seancesCount = (s.getSeances() != null)
                    ? s.getSeances().size() + " séance(s)"
                    : "—";

            String equipementsCount = (s.getEquipements() != null)
                    ? s.getEquipements().size() + " équipement(s)"
                    : "—";

            String horairesCount = (s.getHoraires() != null)
                    ? s.getHoraires().size() + " créneau(x)"
                    : "—";

            model.addRow(new Object[]{
                    s.getId(),
                    s.getLibelle(),
                    s.getDescription(),
                    seancesCount,
                    equipementsCount,
                    horairesCount
            });
        }
    }


    @Override
    public Salle getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Integer id = (Integer) model.getValueAt(row, 0);
        Salle s = new Salle();
        s.setId(id);
        return s;
    }
}
