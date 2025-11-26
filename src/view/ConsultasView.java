
package view;

import controller.ConsultasController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ConsultasView extends javax.swing.JFrame {

    private ConsultasController controller;

    public ConsultasView() {
        initComponents();
        controller = new ConsultasController(this);
        cargarListaConsultas();
        this.setLocationRelativeTo(null); // Centrar ventana
    }

    // ---------------------------
    // GETTERS QUE USA EL CONTROLLER
    // ---------------------------

    public JTable getTablaResultados() {
        return tablaResultados;
    }

    public int getConsultaSeleccionada() {
        return listaConsultas.getSelectedIndex() + 1; // +1 porque tus consultas comienzan desde 1
    }

    public JTextArea getTxtSQL() {
        return txtSQL;
    }

    // ---------------------------
    // CARGA DE LISTA DE CONSULTAS
    // ---------------------------

    private void cargarListaConsultas() {
        DefaultListModel<String> modelo = new DefaultListModel<>();

        modelo.addElement("1. Habitantes entre 4 y 19 años");
        modelo.addElement("2. Habitantes con 70 años");
        modelo.addElement("3. Total viviendas habitadas por entidad");
        modelo.addElement("4. Total viviendas deshabitadas por entidad");
        modelo.addElement("5. Total viviendas de uso temporal");
        modelo.addElement("6. Total viviendas por municipio");
        modelo.addElement("7. % de viviendas deshabitadas por entidad");
        modelo.addElement("8. Habitantes agrupados por entidad y edad");
        modelo.addElement("9. Habitantes agrupados por entidad y sexo");
        modelo.addElement("10. Edad promedio por entidad");
        modelo.addElement("11. Top municipios más habitados");
        modelo.addElement("12. Localidades con población < 500");
        modelo.addElement("13. Adultos mayores por entidad");
        modelo.addElement("14. Viviendas con más de 5 ocupantes");
        modelo.addElement("15. Población por localidad");
        modelo.addElement("16. Habitantes por rangos de edad");
        modelo.addElement("17. Entidades con > 1 millón habitantes");
        modelo.addElement("18. Habitadas vs deshabitadas por entidad");

        listaConsultas.setModel(modelo);
    }

    // ---------------------------
    // ACTUALIZAR SQL AL SELECCIONAR CONSULTA
    // ---------------------------

    private void mostrarSQLSeleccionado() {
        int num = getConsultaSeleccionada();
        if (num <= 0) {
            txtSQL.setText("");
            return;
        }

        // Reusar el DAO desde el controller
        String sql = controller.getDAO().getSQL(num);

        txtSQL.setText(sql);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        btnRegresar = new javax.swing.JButton();
        jScrollPaneLista = new javax.swing.JScrollPane();
        listaConsultas = new javax.swing.JList();
        jScrollPaneSQL = new javax.swing.JScrollPane();
        txtSQL = new javax.swing.JTextArea();
        btnEjecutar = new javax.swing.JButton();
        jScrollPaneTabla = new javax.swing.JScrollPane();
        tablaResultados = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Consultas SQL");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setText("Consultas del Proyecto");
        getContentPane().add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 350, 30));

        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 10, 150, 30));

        listaConsultas.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        listaConsultas.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                listaConsultasValueChanged(evt);
            }
        });
        jScrollPaneLista.setViewportView(listaConsultas);

        getContentPane().add(jScrollPaneLista, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 300, 450));

        txtSQL.setEditable(false);
        txtSQL.setColumns(20);
        txtSQL.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        txtSQL.setRows(5);
        jScrollPaneSQL.setViewportView(txtSQL);

        getContentPane().add(jScrollPaneSQL, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 60, 580, 180));

        btnEjecutar.setText("Ejecutar Consulta");
        btnEjecutar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEjecutarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEjecutar, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 250, 160, 35));

        tablaResultados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPaneTabla.setViewportView(tablaResultados);

        getContentPane().add(jScrollPaneTabla, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 300, 580, 210));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEjecutarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEjecutarActionPerformed
        controller.ejecutarConsulta();
    }//GEN-LAST:event_btnEjecutarActionPerformed

    private void listaConsultasValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listaConsultasValueChanged
        if (!evt.getValueIsAdjusting()) {
            mostrarSQLSeleccionado();
        }
    }//GEN-LAST:event_listaConsultasValueChanged

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    public static void main(String args[]) {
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
            java.util.logging.Logger.getLogger(DiccionarioView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DiccionarioView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DiccionarioView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DiccionarioView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DiccionarioView().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEjecutar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JScrollPane jScrollPaneLista;
    private javax.swing.JScrollPane jScrollPaneSQL;
    private javax.swing.JScrollPane jScrollPaneTabla;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JList listaConsultas;
    private javax.swing.JTable tablaResultados;
    private javax.swing.JTextArea txtSQL;
    // End of variables declaration//GEN-END:variables

    public ConsultasController getController() {
        return controller;
    }
}
