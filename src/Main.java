import admin.AdminDashboard;

import javax.swing.*;

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        AdminDashboard dashboard = new AdminDashboard();
        dashboard.setVisible(true);
    });
}