package gui_util;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;


public abstract class GenericPanel <T> extends JPanel {
    protected JTable table = new JTable();
    protected DefaultTableModel model = new DefaultTableModel();
    protected JButton btnAjouter = new JButton("Ajouter");
    protected JButton btnModifier = new JButton("Modifier");
    protected JButton btnSupprimer = new JButton("Supprimer");
    protected JButton btnActualiser = new JButton("Actualiser");

    public GenericPanel(String[] columns) {
        setLayout(new BorderLayout());
        model.setColumnIdentifiers(columns);
        table.setModel(model);
        JScrollPane scrollPane = new JScrollPane(table);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.add(btnAjouter);
        buttonPanel.add(btnModifier);
        buttonPanel.add(btnSupprimer);
        buttonPanel.add(btnActualiser);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public abstract void updateTable(List<T> list);
    public abstract T getSelectedItem();

    public JButton getBtnAjouter() { return btnAjouter; }
    public JButton getBtnModifier() { return btnModifier; }
    public JButton getBtnSupprimer() { return btnSupprimer; }
    public JButton getBtnActualiser() { return btnActualiser; }
    public JTable getTable() { return table; }
}
