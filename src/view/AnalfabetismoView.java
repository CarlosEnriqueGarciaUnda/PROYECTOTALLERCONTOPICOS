
package view;
import controller.AnalfabetismoController;
import model.Analfabetismo;
import java.awt.Font;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AnalfabetismoView extends javax.swing.JFrame {
    private AnalfabetismoController controller;

    public AnalfabetismoView() {
        initComponents();
pack(); // opcional
setSize(900, 600);
setLocationRelativeTo(null);

        controller = new AnalfabetismoController(this);

        configurarComponentes();
        controller.cargarDatosIniciales();
    }

    private void Tabla_aMouseClicked(java.awt.event.MouseEvent evt) {
        int fila = Tabla_a.getSelectedRow();
        if (fila == -1) return;

        jTextField1.setEditable(false);
        jTextField2.setEditable(false);
        jTextField3.setEditable(false);

        jTextField1.setText(Tabla_a.getValueAt(fila, 0).toString());
        jTextField2.setText(Tabla_a.getValueAt(fila, 1).toString());
        jTextField3.setText(Tabla_a.getValueAt(fila, 2).toString());
        jTextField4.setText(Tabla_a.getValueAt(fila, 3).toString());
        jTextField5.setText(Tabla_a.getValueAt(fila, 4).toString());
        jTextField6.setText(Tabla_a.getValueAt(fila, 5).toString());
        jTextField7.setText(Tabla_a.getValueAt(fila, 6).toString());
        jTextField8.setText(Tabla_a.getValueAt(fila, 7).toString());
        jTextField9.setText(Tabla_a.getValueAt(fila, 8).toString());
        jTextField10.setText(Tabla_a.getValueAt(fila, 9).toString());
        jTextField11.setText(Tabla_a.getValueAt(fila, 10).toString());
        jTextField12.setText(Tabla_a.getValueAt(fila, 11).toString());
        jTextField13.setText(Tabla_a.getValueAt(fila, 12).toString());
        jTextField14.setText(Tabla_a.getValueAt(fila, 13).toString());
        jTextField15.setText(Tabla_a.getValueAt(fila, 14).toString());
        jTextField16.setText(Tabla_a.getValueAt(fila, 15).toString());
        jTextField17.setText(Tabla_a.getValueAt(fila, 16).toString());
        jTextField18.setText(Tabla_a.getValueAt(fila, 17).toString());
        jTextField19.setText(Tabla_a.getValueAt(fila, 18).toString());
        jTextField20.setText(Tabla_a.getValueAt(fila, 19).toString());
        jTextField21.setText(Tabla_a.getValueAt(fila, 20).toString());
    }

private void configurarComponentes() {
        // Pone las claves primarias como no editables
        jTextField1.setEditable(false); // ENTIDAD
        jTextField2.setEditable(false); // MUN
        jTextField3.setEditable(false); // LOC
        
        // Ajuste visual de la tabla
        Tabla_a.getTableHeader().setFont(new Font("Segoe UI", Font.PLAIN, 10));
        Tabla_a.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        // Asignación de nombres de columnas a Labels (basado en el XML)
        jLabel1.setText("ENTIDAD");
        jLabel2.setText("MUN");
        jLabel3.setText("LOC");
        jLabel4.setText("P3A5_NOA");
        jLabel5.setText("P3A5_NOA_F");
        jLabel6.setText("P3A5_NOA_M");
        jLabel7.setText("P6A11_NOA");
        jLabel8.setText("P6A11_NOAF");
        jLabel9.setText("P6A11_NOAM");
        jLabel10.setText("P12A14NOA");
        jLabel11.setText("P12A14NOAF");
        jLabel12.setText("P12A14NOAM");
        jLabel13.setText("P8A14AN");
        jLabel14.setText("P8A14AN_F");
        jLabel15.setText("P8A14AN_M");
        jLabel16.setText("P15YM_AN");
        jLabel17.setText("P15YM_AN_F");
        jLabel18.setText("P15YM_AN_M");
        jLabel19.setText("P15YM_SE");
        jLabel20.setText("P15YM_SE_F");
        jLabel21.setText("P15YM_SE_M");
    }

    /**
     * Rellena la JTable con los datos recibidos del Controller.
     */
    public void cargarTabla(List<Analfabetismo> datos) {
        DefaultTableModel modelo = (DefaultTableModel) Tabla_a.getModel();
        modelo.setRowCount(0); // Limpiar la tabla

        for (Analfabetismo a : datos) {
            Object[] fila = new Object[]{
                a.getEntidad(), a.getMun(), a.getLoc(),
                a.getP3a5_noa(), a.getP3a5_noa_f(), a.getP3a5_noa_m(),
                a.getP6a11_noa(), a.getP6a11_noaf(), a.getP6a11_noam(),
                a.getP12a14noa(), a.getP12a14noaf(), a.getP12a14noam(),
                a.getP8a14an(), a.getP8a14an_f(), a.getP8a14an_m(),
                a.getP15ym_an(), a.getP15ym_an_f(), a.getP15ym_an_m(),
                a.getP15ym_se(), a.getP15ym_se_f(), a.getP15ym_se_m()
            };
            modelo.addRow(fila);
        }
    }

    /**
     * Limpia los campos de texto y restablece edición de claves como OFF.
     */
    public void nuevo() {
        JTextField[] fields = {
            jTextField1, jTextField2, jTextField3, jTextField4, jTextField5, jTextField6,
            jTextField7, jTextField8, jTextField9, jTextField10, jTextField11, jTextField12,
            jTextField13, jTextField14, jTextField15, jTextField16, jTextField17, jTextField18,
            jTextField19, jTextField20, jTextField21
        };

        for (JTextField field : fields) {
            field.setText("");
        }
        jTextField1.setEditable(false);
        jTextField2.setEditable(false);
        jTextField3.setEditable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla_a = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jTextField7 = new javax.swing.JTextField();
        jTextField8 = new javax.swing.JTextField();
        jTextField9 = new javax.swing.JTextField();
        jTextField10 = new javax.swing.JTextField();
        jTextField11 = new javax.swing.JTextField();
        jTextField12 = new javax.swing.JTextField();
        jTextField13 = new javax.swing.JTextField();
        jTextField14 = new javax.swing.JTextField();
        jTextField15 = new javax.swing.JTextField();
        jTextField16 = new javax.swing.JTextField();
        jTextField17 = new javax.swing.JTextField();
        jTextField18 = new javax.swing.JTextField();
        jTextField19 = new javax.swing.JTextField();
        jTextField20 = new javax.swing.JTextField();
        jTextField21 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        jTabbedPane1 = new javax.swing.JTabbedPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setFocusableWindowState(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Tabla_a.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ""}
            },
            new String [] {
                "ENTIDAD ", "MUN ", "LOC ", "P3A5_NOA ", "P3A5_NOA_F ", "P3A5_NOA_M ", "P6A11_NOA ", "P6A11_NOAF ", "P6A11_NOAM ", "P12A14NOA ", "P12A14NOAF ", "P12A14NOAM ", "P8A14AN ", "P8A14AN_F ", "P8A14AN_M ", "P15YM_AN ", "P15YM_AN_F ", "P15YM_AN_M ", "P15YM_SE ", "P15YM_SE_F ", "P15YM_SE_M "
            }
        ));
        Tabla_a.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Tabla_aMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(Tabla_a);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 1050, 430));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel1.setText("jLabel1");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 480, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel2.setText("jLabel2");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 510, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel3.setText("jLabel2");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 540, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel4.setText("jLabel2");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 570, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel5.setText("jLabel2");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 610, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel6.setText("jLabel6");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 480, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel7.setText("jLabel7");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 510, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel8.setText("jLabel8");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 540, -1, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel9.setText("jLabel9");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 570, -1, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel10.setText("jLabel10");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 610, -1, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel11.setText("jLabel11");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 480, -1, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel12.setText("jLabel12");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 510, -1, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel13.setText("jLabel13");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 540, -1, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel14.setText("jLabel14");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 570, -1, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel15.setText("jLabel15");
        getContentPane().add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 610, -1, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel16.setText("jLabel16");
        getContentPane().add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 480, -1, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel17.setText("jLabel17");
        getContentPane().add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 510, -1, -1));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel18.setText("jLabel18");
        getContentPane().add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 540, -1, -1));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel19.setText("jLabel19");
        getContentPane().add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 570, -1, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel20.setText("jLabel20");
        getContentPane().add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 600, -1, -1));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel21.setText("jLabel21");
        getContentPane().add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 480, -1, -1));
        getContentPane().add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 480, 130, -1));
        getContentPane().add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 510, 130, -1));
        getContentPane().add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 540, 130, -1));
        getContentPane().add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 570, 130, -1));
        getContentPane().add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 610, 130, -1));
        getContentPane().add(jTextField6, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 480, 130, -1));
        getContentPane().add(jTextField7, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 510, 130, -1));
        getContentPane().add(jTextField8, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 540, 130, -1));
        getContentPane().add(jTextField9, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 570, 130, -1));
        getContentPane().add(jTextField10, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 610, 130, -1));
        getContentPane().add(jTextField11, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 480, 130, -1));
        getContentPane().add(jTextField12, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 510, 130, -1));
        getContentPane().add(jTextField13, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 540, 130, -1));
        getContentPane().add(jTextField14, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 570, 130, -1));
        getContentPane().add(jTextField15, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 610, 130, -1));
        getContentPane().add(jTextField16, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 480, 100, -1));
        getContentPane().add(jTextField17, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 510, 100, -1));
        getContentPane().add(jTextField18, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 540, 100, -1));
        getContentPane().add(jTextField19, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 570, 100, -1));
        getContentPane().add(jTextField20, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 600, 100, -1));
        getContentPane().add(jTextField21, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 480, 130, -1));

        jButton1.setText("Agregar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 0, -1, -1));

        jButton2.setText("Actualizar");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 0, -1, -1));

        jButton3.setText("Eliminar");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 0, -1, -1));

        jButton4.setText("Limpiar");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 0, -1, -1));

        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 0, -1, -1));
        getContentPane().add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 10, -1, -1));

        setSize(new java.awt.Dimension(1332, 978));
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // Agregar: habilitar claves y luego crear el registro
        jTextField1.setEditable(true);
        jTextField2.setEditable(true);
        jTextField3.setEditable(true);

        if (jTextField1.getText().isEmpty() || jTextField2.getText().isEmpty() || jTextField3.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar ENTIDAD, MUN y LOC para agregar un nuevo registro.", "Datos Faltantes", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Analfabetismo a = new Analfabetismo();
            a.setEntidad(Integer.parseInt(jTextField1.getText()));
            a.setMun(Integer.parseInt(jTextField2.getText()));
            a.setLoc(Integer.parseInt(jTextField3.getText()));
            a.setP3a5_noa(parseIntSafe(jTextField4.getText()));
            a.setP3a5_noa_f(parseIntSafe(jTextField5.getText()));
            a.setP3a5_noa_m(parseIntSafe(jTextField6.getText()));
            a.setP6a11_noa(parseIntSafe(jTextField7.getText()));
            a.setP6a11_noaf(parseIntSafe(jTextField8.getText()));
            a.setP6a11_noam(parseIntSafe(jTextField9.getText()));
            a.setP12a14noa(parseIntSafe(jTextField10.getText()));
            a.setP12a14noaf(parseIntSafe(jTextField11.getText()));
            a.setP12a14noam(parseIntSafe(jTextField12.getText()));
            a.setP8a14an(parseIntSafe(jTextField13.getText()));
            a.setP8a14an_f(parseIntSafe(jTextField14.getText()));
            a.setP8a14an_m(parseIntSafe(jTextField15.getText()));
            a.setP15ym_an(parseIntSafe(jTextField16.getText()));
            a.setP15ym_an_f(parseIntSafe(jTextField17.getText()));
            a.setP15ym_an_m(parseIntSafe(jTextField18.getText()));
            a.setP15ym_se(parseIntSafe(jTextField19.getText()));
            a.setP15ym_se_f(parseIntSafe(jTextField20.getText()));
            a.setP15ym_se_m(parseIntSafe(jTextField21.getText()));

            controller.agregarRegistro(a);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Todos los campos deben ser números válidos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } finally {
            jTextField1.setEditable(false);
            jTextField2.setEditable(false);
            jTextField3.setEditable(false);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // Agregar: habilitar claves y luego crear el registro
        jTextField1.setEditable(true);
        jTextField2.setEditable(true);
        jTextField3.setEditable(true);

        if (jTextField1.getText().isEmpty() || jTextField2.getText().isEmpty() || jTextField3.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar ENTIDAD, MUN y LOC para agregar un nuevo registro.", "Datos Faltantes", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Analfabetismo a = new Analfabetismo();
            a.setEntidad(Integer.parseInt(jTextField1.getText()));
            a.setMun(Integer.parseInt(jTextField2.getText()));
            a.setLoc(Integer.parseInt(jTextField3.getText()));
            a.setP3a5_noa(parseIntSafe(jTextField4.getText()));
            a.setP3a5_noa_f(parseIntSafe(jTextField5.getText()));
            a.setP3a5_noa_m(parseIntSafe(jTextField6.getText()));
            a.setP6a11_noa(parseIntSafe(jTextField7.getText()));
            a.setP6a11_noaf(parseIntSafe(jTextField8.getText()));
            a.setP6a11_noam(parseIntSafe(jTextField9.getText()));
            a.setP12a14noa(parseIntSafe(jTextField10.getText()));
            a.setP12a14noaf(parseIntSafe(jTextField11.getText()));
            a.setP12a14noam(parseIntSafe(jTextField12.getText()));
            a.setP8a14an(parseIntSafe(jTextField13.getText()));
            a.setP8a14an_f(parseIntSafe(jTextField14.getText()));
            a.setP8a14an_m(parseIntSafe(jTextField15.getText()));
            a.setP15ym_an(parseIntSafe(jTextField16.getText()));
            a.setP15ym_an_f(parseIntSafe(jTextField17.getText()));
            a.setP15ym_an_m(parseIntSafe(jTextField18.getText()));
            a.setP15ym_se(parseIntSafe(jTextField19.getText()));
            a.setP15ym_se_f(parseIntSafe(jTextField20.getText()));
            a.setP15ym_se_m(parseIntSafe(jTextField21.getText()));

            controller.agregarRegistro(a);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Todos los campos deben ser números válidos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } finally {
            jTextField1.setEditable(false);
            jTextField2.setEditable(false);
            jTextField3.setEditable(false);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        if (jTextField1.getText().isEmpty() || jTextField2.getText().isEmpty() || jTextField3.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un registro de la tabla para eliminar.", "Datos Faltantes", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas eliminar este registro?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        if (opcion != JOptionPane.YES_OPTION) return;

        try {
            int entidad = Integer.parseInt(jTextField1.getText());
            int mun = Integer.parseInt(jTextField2.getText());
            int loc = Integer.parseInt(jTextField3.getText());
            controller.eliminarRegistro(entidad, mun, loc);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error al obtener claves para eliminar. Verifique la selección.", "Error de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // Limpiar
        nuevo();
        jTextField1.setEditable(true);
        jTextField2.setEditable(true);
        jTextField3.setEditable(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        PanelPrincipal p = new PanelPrincipal();
    p.setVisible(true);
    p.setLocationRelativeTo(null); 
    this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    private int parseIntSafe(String s) {
        if (s == null || s.trim().isEmpty()) return 0;
        return Integer.parseInt(s.trim());
    }
    
    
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
            java.util.logging.Logger.getLogger(AnalfabetismoView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AnalfabetismoView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AnalfabetismoView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AnalfabetismoView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AnalfabetismoView().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable Tabla_a;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField13;
    private javax.swing.JTextField jTextField14;
    private javax.swing.JTextField jTextField15;
    private javax.swing.JTextField jTextField16;
    private javax.swing.JTextField jTextField17;
    private javax.swing.JTextField jTextField18;
    private javax.swing.JTextField jTextField19;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField20;
    private javax.swing.JTextField jTextField21;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JTextField jTextField9;
    // End of variables declaration//GEN-END:variables
}
