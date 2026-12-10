/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.sql.CallableStatement;
import javax.swing.JOptionPane;

/**
 * @author Carlos
 */
public class JPagos extends javax.swing.JFrame {

    Conexion2 cx = new Conexion2();

    /**
     * Creates new form JPagos
     */
    public JPagos() {
        initComponents();
        setTitle("Pagos");
        setLocationRelativeTo(null);
        txtID.setEditable(true);
        tbPagos.setDefaultEditor(Object.class, null);
      setSize(750, 500);
        setLocationRelativeTo(null);

        if (cx.conectar("127.0.0.1", "3306", "renta_casas_departamentos", "root", "") == 1) {
            cx.seleccionar("SELECT id_contrato FROM contratos ORDER BY id_contrato", cbContrato);
            cargarTabla("");
        } else {
            JOptionPane.showMessageDialog(this, "No hay conexión con MySQL");
        }
    }

    private void cargarTabla(String filtro) {
        String sql = "SELECT p.id_pago, p.id_contrato, p.fecha_pago, p.monto, p.metodo_pago, p.periodo, p.estado FROM vista_pagos_detalle p INNER JOIN contratos c ON p.id_contrato = c.id_contrato WHERE CONCAT(p.id_pago, ' ', p.periodo, ' ', p.estado, ' ', c.id_contrato) LIKE ?";
    //    cx.entablar(sql, tbPagos, filtro);
    }

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        cargarTabla(txtBuscar.getText().trim());
    }

    private void btnInsertarActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtID.getText().trim().isEmpty() || txtFecha.getText().trim().isEmpty() || txtMonto.getText().trim().isEmpty() || txtPeriodo.getText().trim().isEmpty() || cbContrato.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos");
            return;
        }
        try {
            CallableStatement llamada = cx.con.prepareCall("{CALL registrar_pago(?,?,?,?,?,?,?)}");
            llamada.setInt(1, Integer.parseInt(txtID.getText()));
            llamada.setInt(2, Integer.parseInt(cbContrato.getSelectedItem().toString()));
            llamada.setString(3, txtFecha.getText());
            llamada.setDouble(4, Double.parseDouble(txtMonto.getText()));
            llamada.setString(5, cbMetodo.getSelectedItem().toString());
            llamada.setString(6, txtPeriodo.getText());
            llamada.setString(7, cbEstado.getSelectedItem().toString());
            llamada.execute();
            JOptionPane.showMessageDialog(this, "Pago registrado");
            cargarTabla("");
            limpiarCampos();
            llamada.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtID.getText().trim().isEmpty() || txtFecha.getText().trim().isEmpty() || txtMonto.getText().trim().isEmpty() || txtPeriodo.getText().trim().isEmpty() || cbContrato.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un pago y completa los campos");
            return;
        }
        try {
            CallableStatement llamada = cx.con.prepareCall("{CALL actualizar_pago(?,?,?,?,?,?,?)}");
            llamada.setInt(1, Integer.parseInt(txtID.getText()));
            llamada.setInt(2, Integer.parseInt(cbContrato.getSelectedItem().toString()));
            llamada.setString(3, txtFecha.getText());
            llamada.setDouble(4, Double.parseDouble(txtMonto.getText()));
            llamada.setString(5, cbMetodo.getSelectedItem().toString());
            llamada.setString(6, txtPeriodo.getText());
            llamada.setString(7, cbEstado.getSelectedItem().toString());
            llamada.execute();
            JOptionPane.showMessageDialog(this, "Pago actualizado");
            cargarTabla("");
            limpiarCampos();
            llamada.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {
        limpiarCampos();
        cargarTabla("");
    }

    private void tbPagosMouseClicked(java.awt.event.MouseEvent evt) {
        int fila = tbPagos.getSelectedRow();
        if (fila >= 0) {
            txtID.setText(tbPagos.getValueAt(fila, 0).toString());
            cbContrato.setSelectedItem(tbPagos.getValueAt(fila, 1).toString());
            txtFecha.setText(tbPagos.getValueAt(fila, 2).toString());
            txtMonto.setText(tbPagos.getValueAt(fila, 3).toString());
            cbMetodo.setSelectedItem(tbPagos.getValueAt(fila, 4).toString());
            txtPeriodo.setText(tbPagos.getValueAt(fila, 5).toString());
            cbEstado.setSelectedItem(tbPagos.getValueAt(fila, 6).toString());
        }
    }

    private void limpiarCampos() {
        txtID.setText("");
        txtFecha.setText("");
        txtMonto.setText("");
        txtBuscar.setText("");
        txtPeriodo.setText("");
        tbPagos.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        txtFecha = new javax.swing.JTextField();
        txtMonto = new javax.swing.JTextField();
        txtBuscar = new javax.swing.JTextField();
        cbContrato = new javax.swing.JComboBox<>();
        cbMetodo = new javax.swing.JComboBox<>();
        cbEstado = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbPagos = new javax.swing.JTable();
        btnBuscar = new javax.swing.JButton();
        btnInsertar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtPeriodo = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Id:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 19, -1, -1));

        jLabel2.setText("Fecha:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 64, -1, -1));

        jLabel3.setText("Monto:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 110, -1, -1));

        jLabel4.setText("Buscar:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 152, -1, -1));

        txtID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDActionPerformed(evt);
            }
        });
        getContentPane().add(txtID, new org.netbeans.lib.awtextra.AbsoluteConstraints(73, 16, 96, -1));
        getContentPane().add(txtFecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(73, 61, 96, -1));
        getContentPane().add(txtMonto, new org.netbeans.lib.awtextra.AbsoluteConstraints(73, 107, 96, -1));
        getContentPane().add(txtBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(73, 149, 96, -1));

        cbContrato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbContratoActionPerformed(evt);
            }
        });
        getContentPane().add(cbContrato, new org.netbeans.lib.awtextra.AbsoluteConstraints(202, 16, 96, -1));

        cbMetodo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Transferencia", "Efectivo", "Tarjeta" }));
        getContentPane().add(cbMetodo, new org.netbeans.lib.awtextra.AbsoluteConstraints(307, 16, -1, -1));

        cbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pagado", "Pendiente", "Cancelado", " " }));
        cbEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbEstadoActionPerformed(evt);
            }
        });
        getContentPane().add(cbEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(442, 16, -1, -1));

        tbPagos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbPagos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPagosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbPagos);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 245, 744, 343));

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        getContentPane().add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(202, 60, -1, -1));

        btnInsertar.setText("Insertar");
        btnInsertar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInsertarActionPerformed(evt);
            }
        });
        getContentPane().add(btnInsertar, new org.netbeans.lib.awtextra.AbsoluteConstraints(307, 60, -1, -1));

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        getContentPane().add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(442, 60, -1, -1));

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        getContentPane().add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(552, 60, -1, -1));

        jLabel5.setText("Periodo:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 187, -1, -1));
        getContentPane().add(txtPeriodo, new org.netbeans.lib.awtextra.AbsoluteConstraints(81, 184, 118, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/abstract_pattern_design_background_2007.jpg"))); // NOI18N
        jLabel6.setText("jLabel6");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 3850, 4780));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIDActionPerformed

    private void cbContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbContratoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbContratoActionPerformed

    private void cbEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbEstadoActionPerformed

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
            java.util.logging.Logger.getLogger(JPagos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JPagos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JPagos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JPagos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JPagos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnInsertar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JComboBox<String> cbContrato;
    private javax.swing.JComboBox<String> cbEstado;
    private javax.swing.JComboBox<String> cbMetodo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbPagos;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JTextField txtPeriodo;
    // End of variables declaration//GEN-END:variables
}
