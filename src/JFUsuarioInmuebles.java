
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
/**
 *
 * @author ultra
 */
public class JFUsuarioInmuebles extends javax.swing.JFrame {

    private int idUsuario;
    private ImageIcon cartel;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JFUsuarioInmuebles.class.getName());

    /**
     * Creates new form JFUsuarioInmuebles
     */
    private Conexion2 cnx = new Conexion2();
    private ArrayList<Integer> lista = new ArrayList<>();   // ids de inmuebles disponibles
    private int pos = 0;                                    // cuál estamos viendo
    private int idInquilino = -1;                           // se busca con el idUsuario

    public JFUsuarioInmuebles(int idUsuario) {

        this.idUsuario = idUsuario;
        initComponents();
        setResizable(false);//bloquear la ventana
        setTitle("Ventana Inquilino");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(650, 450);              // antes estaba 600x450 y cortaba los botones
        setLocationRelativeTo(null);
        setResizable(false);

        if (cnx.conectar("localhost", "renta_casas_departamentos", "root", "") == 1) {
            buscarInquilino();
            cargarLista();
        } else {
            JOptionPane.showMessageDialog(this, "Sin conexion a la base de datos");
        }

    }
    // Con el id del usuario que inició sesión, busca su id_inquilino

    private void buscarInquilino() {
        try {
            PreparedStatement ps = cnx.con.prepareStatement("SELECT id_inquilino FROM inquilinos WHERE id_usuario=?");
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idInquilino = rs.getInt(1);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

// Guarda los ids de los inmuebles disponibles
    private void cargarLista() {
        lista.clear();
        try {
            Statement st = cnx.con.createStatement();
            ResultSet rs = st.executeQuery("SELECT id_inmueble FROM inmuebles WHERE estado='Disponible'");
            while (rs.next()) {
                lista.add(rs.getInt(1));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
        pos = 0;
        mostrar();
    }

// Muestra el inmueble de la posición "pos"
    private void mostrar() {
        if (lista.isEmpty()) {
            LblDescripcion.setText("No hay inmuebles disponibles");
            JTCartel.setIcon(null);
            return;
        }
        try {
            PreparedStatement ps = cnx.con.prepareStatement(
                    "SELECT tipo_inmueble, direccion, ciudad, precio_renta, habitaciones, banos, descripcion, imagen "
                    + "FROM inmuebles WHERE id_inmueble=?");
            ps.setInt(1, lista.get(pos));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                LblDescripcion.setText("<html>" + rs.getString("tipo_inmueble") + " en " + rs.getString("ciudad")
                        + "<br>" + rs.getString("direccion")
                        + "<br>Renta: $" + rs.getBigDecimal("precio_renta")
                        + "<br>Habitaciones: " + rs.getInt("habitaciones") + "  Baños: " + rs.getInt("banos")
                        + "<br>" + rs.getString("descripcion") + "</html>");

                byte[] datos = rs.getBytes("imagen");
                if (datos != null) {
                    ImageIcon foto = new ImageIcon(datos);
                    JTCartel.setIcon(new ImageIcon(cnx.escalarImagen(foto.getImage(), 250, 170)));
                } else {
                    JTCartel.setIcon(null);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void anterior() {
        if (pos > 0) {
            pos--;
            mostrar();
        }
    }

    private void siguiente() {
        if (pos < lista.size() - 1) {
            pos++;
            mostrar();
        }
    }

    private void comprar() {
        if (lista.isEmpty()) {
            return;
        }
        if (idInquilino == -1) {
            JOptionPane.showMessageDialog(this, "Tu usuario no es un inquilino, no puedes enviar solicitudes");
            return;
        }
        try {
            PreparedStatement ps = cnx.con.prepareStatement(
                    "INSERT INTO solicitudes (id_inmueble, id_inquilino, fecha_solicitud, estado, comentarios) "
                    + "VALUES (?, ?, CURDATE(), 'Pendiente', 'Solicitud desde la aplicacion')");
            ps.setInt(1, lista.get(pos));
            ps.setInt(2, idInquilino);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "¡Solicitud enviada!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JTCartel = new javax.swing.JLabel();
        BtnNueva1 = new javax.swing.JButton();
        BtnNueva2 = new javax.swing.JButton();
        BtnNueva3 = new javax.swing.JButton();
        LblDescripcion = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().add(JTCartel);
        JTCartel.setBounds(270, 100, 235, 268);

        BtnNueva1.setText("Anterior");
        BtnNueva1.addActionListener(this::BtnNueva1ActionPerformed);
        getContentPane().add(BtnNueva1);
        BtnNueva1.setBounds(280, 70, 100, 27);

        BtnNueva2.setText("Siguiente");
        BtnNueva2.addActionListener(this::BtnNueva2ActionPerformed);
        getContentPane().add(BtnNueva2);
        BtnNueva2.setBounds(398, 70, 100, 27);

        BtnNueva3.setText("Comprar");
        BtnNueva3.addActionListener(this::BtnNueva3ActionPerformed);
        getContentPane().add(BtnNueva3);
        BtnNueva3.setBounds(332, 377, 100, 27);

        LblDescripcion.setBackground(new java.awt.Color(255, 255, 255));
        LblDescripcion.setForeground(new java.awt.Color(255, 255, 255));
        LblDescripcion.setText("Descripcion de la propiedad:");
        getContentPane().add(LblDescripcion);
        LblDescripcion.setBounds(20, 0, 170, 350);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("Renta de Casas y departamentos");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 364, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 370, 50);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/C1Yrent.jpg"))); // NOI18N
        jLabel3.setText("jLabel3");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(0, 0, 670, 430);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnNueva1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnNueva1ActionPerformed
       anterior();
    }//GEN-LAST:event_BtnNueva1ActionPerformed

    private void BtnNueva2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnNueva2ActionPerformed
        siguiente();
    }//GEN-LAST:event_BtnNueva2ActionPerformed

    private void BtnNueva3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnNueva3ActionPerformed
         comprar();
    }//GEN-LAST:event_BtnNueva3ActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new JFUsuarioInmuebles(5).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnNueva1;
    private javax.swing.JButton BtnNueva2;
    private javax.swing.JButton BtnNueva3;
    private javax.swing.JLabel JTCartel;
    private javax.swing.JLabel LblDescripcion;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
