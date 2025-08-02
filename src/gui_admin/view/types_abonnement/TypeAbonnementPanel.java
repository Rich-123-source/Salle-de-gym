package gui_admin.view.types_abonnement;

import entite.TypeAbonnement;
import gui_util.GenericPanel;

import java.util.List;

public class TypeAbonnementPanel extends GenericPanel<TypeAbonnement> {
    public TypeAbonnementPanel() {
        super(new String[]{"Code",  "Montant", "Libelle", "Abonnemnt"});
    }

    @Override
    public void updateTable(List<TypeAbonnement> list) {
        model.setRowCount(0);

        for (TypeAbonnement s : list) {
            String abonnementsInfo = (s.getAbonnements() != null)
                    ? s.getAbonnements().size() + " abonnement(s)"
                    : "—";

            model.addRow(new Object[]{
                    s.getCode(),
                    s.getMontant(),
                    s.getLibelle(),
                    abonnementsInfo
            });
        }
    }

    @Override
    public TypeAbonnement getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        String code = (String) model.getValueAt(row, 0);
        TypeAbonnement s = new TypeAbonnement();
        s.setCode(code);
        return s;
    }
}
