package gui_util;

import javax.swing.*;
import java.awt.*;

public class ButtonPanel extends JPanel {
    private JButton saveButton =  new JButton("Enregistrer");
    private JButton cancelButton = new JButton("Annuler");

    public ButtonPanel(){
        this.setLayout(new FlowLayout(FlowLayout.RIGHT));

        this.add(saveButton);
        this.add(cancelButton);
    }

    public JButton getSaveButton() {
        return saveButton;
    }

    public JButton getCancelButton() {
        return cancelButton;
    }
}
