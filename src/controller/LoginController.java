package controller;

import view.LoginView;
import view.PanelPrincipal;
import javax.swing.JOptionPane;

public class LoginController {

    private LoginView view;

    public LoginController(LoginView view) {
        this.view = view;
    }

    public void validarLogin() {
        String user = view.getTxtUsser().getText();
        String pass = String.valueOf(view.getTxtPassword().getPassword());

        if (user.equals("PROFESORA") && pass.equals("Profe1234!")) {
            PanelPrincipal p = new PanelPrincipal();
            p.setVisible(true);
            view.dispose();
        } else {
            JOptionPane.showMessageDialog(view, "Usuario o contraseña incorrectos.");
        }
    }
}
