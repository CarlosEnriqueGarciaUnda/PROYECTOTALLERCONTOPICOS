package view;

import javax.swing.JOptionPane;

public class PanelPrincipal extends javax.swing.JFrame {
public PanelPrincipal() {
    initComponents();
    setSize(900, 600);
    setLocationRelativeTo(null);
    setResizable(false);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JLBienvenido = new javax.swing.JLabel();
        btnAnalfabetismo = new javax.swing.JButton();
        btnDiscapacidad = new javax.swing.JButton();
        btnEdades = new javax.swing.JButton();
        btnConsultas = new javax.swing.JButton();
        btnEntidades = new javax.swing.JButton();
        btnLenguas = new javax.swing.JButton();
        btnLocalidades = new javax.swing.JButton();
        btnMunicipios = new javax.swing.JButton();
        btnSalud = new javax.swing.JButton();
        btnVivienda = new javax.swing.JButton();
        btnDiccionario = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Panel Principal");
        setBackground(new java.awt.Color(255, 255, 255));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        JLBienvenido.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        JLBienvenido.setText("\"Bienvenidos\"");
        getContentPane().add(JLBienvenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 40, -1, -1));

        btnAnalfabetismo.setBackground(new java.awt.Color(224, 224, 224));
        btnAnalfabetismo.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnAnalfabetismo.setText("analfabetismo");
        btnAnalfabetismo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAnalfabetismo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnalfabetismoActionPerformed(evt);
            }
        });
        getContentPane().add(btnAnalfabetismo, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 150, 170, -1));

        btnDiscapacidad.setBackground(new java.awt.Color(224, 224, 224));
        btnDiscapacidad.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnDiscapacidad.setText("discapacidad");
        btnDiscapacidad.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDiscapacidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDiscapacidadActionPerformed(evt);
            }
        });
        getContentPane().add(btnDiscapacidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 260, 170, -1));

        btnEdades.setBackground(new java.awt.Color(224, 224, 224));
        btnEdades.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnEdades.setText("edades");
        btnEdades.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEdades.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEdadesActionPerformed(evt);
            }
        });
        getContentPane().add(btnEdades, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 310, 170, -1));

        btnConsultas.setBackground(new java.awt.Color(0, 0, 255));
        btnConsultas.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnConsultas.setText("CONSULTAS");
        btnConsultas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        getContentPane().add(btnConsultas, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 450, -1, -1));

        btnEntidades.setBackground(new java.awt.Color(224, 224, 224));
        btnEntidades.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnEntidades.setText("entidades");
        btnEntidades.setAutoscrolls(true);
        btnEntidades.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEntidades.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEntidadesActionPerformed(evt);
            }
        });
        getContentPane().add(btnEntidades, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 360, 170, -1));

        btnLenguas.setBackground(new java.awt.Color(224, 224, 224));
        btnLenguas.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnLenguas.setText("lenguas");
        btnLenguas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLenguas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLenguasActionPerformed(evt);
            }
        });
        getContentPane().add(btnLenguas, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 150, 170, -1));

        btnLocalidades.setBackground(new java.awt.Color(224, 224, 224));
        btnLocalidades.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnLocalidades.setText("localidades");
        btnLocalidades.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLocalidades.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLocalidadesActionPerformed(evt);
            }
        });
        getContentPane().add(btnLocalidades, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 200, 170, -1));

        btnMunicipios.setBackground(new java.awt.Color(224, 224, 224));
        btnMunicipios.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnMunicipios.setText("municipios");
        btnMunicipios.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnMunicipios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMunicipiosActionPerformed(evt);
            }
        });
        getContentPane().add(btnMunicipios, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 260, 170, -1));

        btnSalud.setBackground(new java.awt.Color(224, 224, 224));
        btnSalud.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnSalud.setText("salud");
        btnSalud.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSalud.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaludActionPerformed(evt);
            }
        });
        getContentPane().add(btnSalud, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 310, 170, -1));

        btnVivienda.setBackground(new java.awt.Color(224, 224, 224));
        btnVivienda.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnVivienda.setText("vivienda");
        btnVivienda.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnVivienda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViviendaActionPerformed(evt);
            }
        });
        getContentPane().add(btnVivienda, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 360, 170, -1));

        btnDiccionario.setBackground(new java.awt.Color(224, 224, 224));
        btnDiccionario.setFont(new java.awt.Font("Arial", 0, 22)); // NOI18N
        btnDiccionario.setText("diccionario");
        btnDiccionario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDiccionario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDiccionarioActionPerformed(evt);
            }
        });
        getContentPane().add(btnDiccionario, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 200, 170, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAnalfabetismoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnalfabetismoActionPerformed
        new AnalfabetismoView().setVisible(true);
    this.dispose();// opcional
    }//GEN-LAST:event_btnAnalfabetismoActionPerformed

    private void btnDiscapacidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDiscapacidadActionPerformed
        new DiscapacidadView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnDiscapacidadActionPerformed

    private void btnSaludActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaludActionPerformed
        new SaludView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnSaludActionPerformed

    private void btnLenguasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLenguasActionPerformed
        new LenguasView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLenguasActionPerformed

    private void btnEntidadesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEntidadesActionPerformed
        new EntidadesView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnEntidadesActionPerformed

    private void btnEdadesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEdadesActionPerformed
        new EdadesView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnEdadesActionPerformed

    private void btnDiccionarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDiccionarioActionPerformed
        new DiccionarioView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnDiccionarioActionPerformed

    private void btnLocalidadesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLocalidadesActionPerformed
        new LocalidadesView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLocalidadesActionPerformed

    private void btnMunicipiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMunicipiosActionPerformed
        new MunicipiosView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnMunicipiosActionPerformed

    private void btnViviendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViviendaActionPerformed
        new ViviendaView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnViviendaActionPerformed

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
            java.util.logging.Logger.getLogger(PanelPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PanelPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PanelPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PanelPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PanelPrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel JLBienvenido;
    private javax.swing.JButton btnAnalfabetismo;
    private javax.swing.JButton btnConsultas;
    private javax.swing.JButton btnDiccionario;
    private javax.swing.JButton btnDiscapacidad;
    private javax.swing.JButton btnEdades;
    private javax.swing.JButton btnEntidades;
    private javax.swing.JButton btnLenguas;
    private javax.swing.JButton btnLocalidades;
    private javax.swing.JButton btnMunicipios;
    private javax.swing.JButton btnSalud;
    private javax.swing.JButton btnVivienda;
    // End of variables declaration//GEN-END:variables
}
