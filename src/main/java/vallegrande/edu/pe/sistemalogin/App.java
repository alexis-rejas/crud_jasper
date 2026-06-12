package vallegrande.edu.pe.sistemalogin;

import vallegrande.edu.pe.sistemalogin.view.LoginView;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        // Nimbus respeta los colores personalizados de los botones
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}
