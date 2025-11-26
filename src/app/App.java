package app;

import view.LoginView;
import javax.swing.UIManager;

public class App {
    public static void main(String[] args) {

        try {
            // Look and Feel tipo Windows (para que todo se vea más bonito)
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
        } catch (Exception e) {
            System.out.println("No se pudo aplicar el LookAndFeel");
        }

        // Ejecutar login en el hilo de la UI
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                LoginView login = new LoginView();
                login.setLocationRelativeTo(null); // CENTRAR SIEMPRE
                login.setVisible(true);
            }
        });
    }
}
