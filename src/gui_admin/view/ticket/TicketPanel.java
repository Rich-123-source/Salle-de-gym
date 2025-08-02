package gui_admin.view.ticket;

import entite.Paiement;
import entite.Ticket;
import gui_util.GenericPanel;

import java.util.List;

public class TicketPanel extends GenericPanel<Ticket> {
    public TicketPanel() {
        super(new String[]{"Id", "Nombre de seance", "Montant", "Client"});
    }

    @Override
    public void updateTable(List<Ticket> list) {
        model.setRowCount(0);

        for (Ticket s : list) {
            String clientInfo = (s.getClient() != null)
                    ? "Client #" + s.getClient().getId()
                    : "—";

            model.addRow(new Object[]{
                    s.getId(),
                    s.getNombreDeSeances(),
                    s.getMontant(),
                    clientInfo
            });
        }
    }


    @Override
    public Ticket getSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Integer id = (Integer) model.getValueAt(row, 0);
        Ticket s = new Ticket();
        s.setId(id);
        return s;
    }
}
