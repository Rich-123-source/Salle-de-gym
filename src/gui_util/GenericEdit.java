package gui_util;

import javax.swing.*;
import java.awt.*;

public abstract class GenericEdit <Entity> extends JFrame {

    protected JPanel form = new JPanel();
    protected ButtonPanel buttonPanel = new ButtonPanel();
    protected Entity entity ;
    protected GridBagConstraints gridBagConstraints = new GridBagConstraints();

    public abstract void initEntity ();//Permet d'initialiser l'objet a partir des données du formulaire

    public abstract void initForm ();//Permet d'afficher les données de l'objet dans le formulaire

    public GenericEdit (){

    }

    public GenericEdit(Entity entity) {
        this.form.setLayout(new GridBagLayout());
        this.entity = entity ;
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setSize(760, 400);
        Container c = this.getContentPane();
        c.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null); // Center the window on the screen
        form.setLayout(new GridBagLayout());

        c.add(buttonPanel, BorderLayout.SOUTH);
        c.add(form, BorderLayout.CENTER);
    }

    public Entity getEntity() {
        return entity;
    }

    public void setEntity(Entity entity) {
        this.entity = entity;
    }

    public JPanel getForm() {
        return form;
    }

    public JButton getSaveButton() {
        return buttonPanel.getSaveButton();
    }

    public JButton getCancelButton() {
        return buttonPanel.getCancelButton();
    }


    public void afficher(){
        this.setVisible(true);
    }
}
