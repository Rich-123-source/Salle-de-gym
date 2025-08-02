package gui_util;

import service.GenericService;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.util.List;

public abstract class GenericCrudController<T> {

    protected GenericService<T, ?> service;
    protected GenericEdit<T> editView;
    protected GenericPanel<T> listPanel;

    public GenericCrudController(GenericService<T, ?> service,
                                 GenericEdit<T> editView,
                                 GenericPanel<T> listPanel) {
        this.service = service;
        this.editView = editView;
        this.listPanel = listPanel;
        initialiserListeners();
        actualiserTable();
    }

    protected void initialiserListeners() {
        listPanel.getBtnAjouter().addActionListener(e -> ajouter());
        listPanel.getBtnModifier().addActionListener(e -> modifier());
        listPanel.getBtnSupprimer().addActionListener(e -> supprimer());
        listPanel.getBtnActualiser().addActionListener(e -> actualiserTable());
    }

    protected void ajouter() {
        editView.setEntity(creerNouvelObjet());
        editView.afficher();

        remplacerListeners(editView.getSaveButton(), ev -> {
            editView.initEntity();
            service.ajouter(editView.getEntity());
            editView.dispose();
            actualiserTable();
        });
    }

    protected void modifier() {
        T selected = listPanel.getSelectedItem();
        if (selected != null) {
            editView.setEntity(selected);
            editView.initForm();
            editView.afficher();

            remplacerListeners(editView.getSaveButton(), ev -> {
                editView.initEntity();
                service.modifier(editView.getEntity());
                editView.dispose();
                actualiserTable();
            });
        }
    }

    protected void supprimer() {
        T selected = listPanel.getSelectedItem();
        if (selected != null) {
            int confirm = JOptionPane.showConfirmDialog(null,
                    "Confirmer la suppression ?", "Suppression", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                service.supprimer(selected);
                actualiserTable();
            }
        }
    }

    protected void actualiserTable() {
        List<T> list = service.listerTous();
        listPanel.updateTable(list);
    }

    protected abstract T creerNouvelObjet();

    protected void remplacerListeners(JButton bouton, ActionListener nouveau) {
        for (ActionListener al : bouton.getActionListeners()) {
            bouton.removeActionListener(al);
        }
        bouton.addActionListener(nouveau);
    }
}
