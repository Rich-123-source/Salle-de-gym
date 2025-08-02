package gui_admin.view.paiement;

import entite.MoyenDePaiement;
import entite.Paiement;
import gui_util.GenericPanel;

import java.util.List;

public class PaiementPanel extends GenericPanel<Paiement> {
    public PaiementPanel() {
        super(new String[]{"Id", "Date de paiement", "Montant", "Moyen de paiement", "Abonnemnt"});
    }

    @Override
    public void updateTable(List<Paiement> list) {
        model.setRowCount(0);

        for (Paiement s : list) {
            String moyenCode = (s.getMoyen() != null) ? s.getMoyen().getCode() : "—";
            String aboId = (s.getAbonnement() != null) ? String.valueOf(s.getAbonnement().getId()) : "—";

            model.addRow(new Object[]{
                    s.getId(),
                    s.getDateDePaiement(),
                    s.getMontant(),
                    moyenCode,
                    aboId
            });
        }
    }


    @Override
    public Paiement getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Integer id = (Integer) model.getValueAt(row, 0);
        Paiement s = new Paiement();
        s.setId(id);
        return s;
    }
}
