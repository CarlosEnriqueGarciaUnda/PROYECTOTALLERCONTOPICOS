package view;

import javax.swing.*;
import controller.LoginController;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class LoginView extends javax.swing.JFrame {

    private LoginController controller;

    public LoginView() {
    initComponents();

    controller = new LoginController(this);

    this.setSize(1000, 650);
    this.setResizable(false);

    pack(); // 🔥 Primero deja a NetBeans ajustar el layout
    setLocationRelativeTo(null); // 🔥 Luego lo centras tú
    }

    // Getters correctos según tu XML:
    public JTextField getTxtUsser() {
        return txtUsser;
    }

    public JPasswordField getTxtPassword() {
        return txtPassword;
    }
    
    private JLabel backgroundImage;
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        backgroundPanel = new javax.swing.JPanel(){
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image bg = new ImageIcon(getClass().getResource("/resources/background.jpg")).getImage();
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        cardPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblLogo = new javax.swing.JLabel();
        lblPlease = new javax.swing.JLabel();
        lblUsser = new javax.swing.JLabel();
        txtUsser = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        chkRemember = new javax.swing.JCheckBox();
        btnSignIn = new javax.swing.JButton();
        lblFooter = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login - Sistema INEGI");
        setName("frame1"); // NOI18N

        backgroundPanel.setMinimumSize(new java.awt.Dimension(0, 0));

        cardPanel.setBackground(new java.awt.Color(255, 255, 255));
        cardPanel.setMinimumSize(new java.awt.Dimension(0, 0));
        cardPanel.setPreferredSize(new java.awt.Dimension(225, 373));

        lblTitle.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        lblTitle.setText("\"Bienvenido\"");

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/logomenu.png"))); // NOI18N

        lblPlease.setText("Please login");

        lblUsser.setText("Usser");

        txtUsser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUsserActionPerformed(evt);
            }
        });

        lblPassword.setText("Password");

        chkRemember.setText("Remember me");
        chkRemember.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkRememberActionPerformed(evt);
            }
        });

        btnSignIn.setText("Sign In");
        btnSignIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSignInActionPerformed(evt);
            }
        });

        lblFooter.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblFooter.setText("© 2017–2023");

        org.jdesktop.layout.GroupLayout cardPanelLayout = new org.jdesktop.layout.GroupLayout(cardPanel);
        cardPanel.setLayout(cardPanelLayout);
        cardPanelLayout.setHorizontalGroup(
            cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(org.jdesktop.layout.GroupLayout.TRAILING, cardPanelLayout.createSequentialGroup()
                .add(0, 20, Short.MAX_VALUE)
                .add(cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(org.jdesktop.layout.GroupLayout.TRAILING, cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                        .add(cardPanelLayout.createSequentialGroup()
                            .add(cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                                .add(lblPassword)
                                .add(lblUsser))
                            .add(29, 29, 29)
                            .add(cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING, false)
                                .add(txtUsser, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                                .add(txtPassword)))
                        .add(org.jdesktop.layout.GroupLayout.TRAILING, cardPanelLayout.createSequentialGroup()
                            .add(chkRemember)
                            .add(53, 53, 53)))
                    .add(org.jdesktop.layout.GroupLayout.TRAILING, btnSignIn, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 187, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(18, 18, 18))
            .add(cardPanelLayout.createSequentialGroup()
                .add(cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.TRAILING)
                    .add(org.jdesktop.layout.GroupLayout.LEADING, cardPanelLayout.createSequentialGroup()
                        .add(36, 36, 36)
                        .add(cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.TRAILING)
                            .add(org.jdesktop.layout.GroupLayout.LEADING, cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                                .add(org.jdesktop.layout.GroupLayout.TRAILING, lblTitle)
                                .add(org.jdesktop.layout.GroupLayout.TRAILING, cardPanelLayout.createSequentialGroup()
                                    .add(lblPlease)
                                    .add(49, 49, 49)))
                            .add(cardPanelLayout.createSequentialGroup()
                                .add(lblLogo)
                                .add(23, 23, 23))))
                    .add(org.jdesktop.layout.GroupLayout.LEADING, cardPanelLayout.createSequentialGroup()
                        .add(71, 71, 71)
                        .add(lblFooter)))
                .addContainerGap(org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        cardPanelLayout.setVerticalGroup(
            cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(cardPanelLayout.createSequentialGroup()
                .add(30, 30, 30)
                .add(lblTitle)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(lblLogo)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(lblPlease)
                .add(11, 11, 11)
                .add(cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.BASELINE)
                    .add(lblUsser)
                    .add(txtUsser, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.UNRELATED)
                .add(cardPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.BASELINE)
                    .add(lblPassword)
                    .add(txtPassword, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.UNRELATED)
                .add(chkRemember)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.UNRELATED)
                .add(btnSignIn)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.UNRELATED)
                .add(lblFooter)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        org.jdesktop.layout.GroupLayout backgroundPanelLayout = new org.jdesktop.layout.GroupLayout(backgroundPanel);
        backgroundPanel.setLayout(backgroundPanelLayout);
        backgroundPanelLayout.setHorizontalGroup(
            backgroundPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(backgroundPanelLayout.createSequentialGroup()
                .add(336, 336, 336)
                .add(cardPanel, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(339, Short.MAX_VALUE))
        );
        backgroundPanelLayout.setVerticalGroup(
            backgroundPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(org.jdesktop.layout.GroupLayout.TRAILING, backgroundPanelLayout.createSequentialGroup()
                .addContainerGap(106, Short.MAX_VALUE)
                .add(cardPanel, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(88, 88, 88))
        );

        getContentPane().add(backgroundPanel, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtUsserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUsserActionPerformed

    private void chkRememberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkRememberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chkRememberActionPerformed

    private void btnSignInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignInActionPerformed
                                

String user = txtUsser.getText().trim();
        String pass = String.valueOf(txtPassword.getPassword()).trim();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor llena todos los campos.", 
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Credenciales correctas
        if (user.equals("PROFESORA") && pass.equals("Profe1234!")) {
            JOptionPane.showMessageDialog(this, "Bienvenida profesora");

            PanelPrincipal p = new PanelPrincipal();
    p.setVisible(true);
    p.setLocationRelativeTo(null);
    p.setResizable(false);
    this.dispose();

        } else {
            JOptionPane.showMessageDialog(this, 
                    "Usuario o contraseña incorrectos",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSignInActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginView().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel backgroundPanel;
    private javax.swing.JButton btnSignIn;
    private javax.swing.JPanel cardPanel;
    private javax.swing.JCheckBox chkRemember;
    private javax.swing.JLabel lblFooter;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPlease;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUsser;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsser;
    // End of variables declaration//GEN-END:variables
}
