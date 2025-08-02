package gui_admin.view.moyens_paiement;

import entite.Client;
import entite.MoyenDePaiement;
import gui_util.GenericPanel;

import java.util.List;

public class MoyenPaiementPanel extends GenericPanel<MoyenDePaiement> {
    public MoyenPaiementPanel() {
        super(new String[]{"Code", "Libelle", "Paiement"});
    }

    @Override
    public void updateTable(List<MoyenDePaiement> list) {
        model.setRowCount(0);
        for (MoyenDePaiement s : list) {
            String nombrePaiements = (s.getPaiements() != null)
                    ? s.getPaiements().size() + " paiement(s)"
                    : "—";

            model.addRow(new Object[]{
                    s.getCode(),
                    s.getLibelle(),
                    nombrePaiements
            });
        }
    }


    @Override
    public MoyenDePaiement getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        String code = (String) model.getValueAt(row, 0);
        MoyenDePaiement s = new MoyenDePaiement();
        s.setCode(code);
        return s;
    }
}

