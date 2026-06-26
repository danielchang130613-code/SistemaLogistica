
package views;

import Main.SistemaLogistica;
import javax.swing.*;


public class VentanaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());

    private SistemaLogistica sistema;
    private VentanaPrincipal ventanap;
   
    public VentanaPrincipal(SistemaLogistica sistema) {
      this.sistema= sistema;
     
        initComponents();
        cargarDatosEjemplo();
        setLocationRelativeTo(null);
        setTitle("Sistema Logíastica - Menú Principal");
    }
    
    public VentanaPrincipal() {
    this.sistema = new SistemaLogistica();
    initComponents();
    cargarDatosEjemplo();
    setLocationRelativeTo(null);
    setTitle("Sistema Logística - Menú Principal");
}
 private void cargarDatosEjemplo() {
        sistema.agregarUbicacion("CUB", "HAV", "La Habana", "Provincia");
        sistema.agregarUbicacion("HAV", "HAV01", "Almacén Central", "ALMACEN");
        sistema.agregarUbicacion("HAV", "HAV02", "Tienda 23", "TIENDA");
        sistema.agregarUbicacion("HAV", "HAV03", "Almacén del Puerto", "ALMACEN");
        sistema.agregarUbicacion("CUB", "SCU", "Santiago de Cuba", "Provincia");
        sistema.agregarUbicacion("SCU", "SCU01", "Tienda Oriente", "TIENDA");
        sistema.agregarUbicacion("SCU", "SCU02", "Almacén Sur", "ALMACEN");
        
        sistema.agregarConexion("HAV01", "HAV02", 5.5);
        sistema.agregarConexion("HAV01", "HAV03", 3.0);
        sistema.agregarConexion("HAV02", "SCU01", 8.5);
        sistema.agregarConexion("HAV03", "SCU01", 7.0);
        sistema.agregarConexion("SCU01", "SCU02", 4.0);
    }
 
 public void mostrarVentana() {
    this.setVisible(true);
    this.toFront();  
}
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnUbicaciones = new javax.swing.JButton();
        btnConexiones = new javax.swing.JButton();
        btnRutas = new javax.swing.JButton();
        btnRutas1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistem Logística- Gestión de Ubicaciones y RUtas");
        setSize(new java.awt.Dimension(1200, 750));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 204));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("SISTEMA DE LOGÍSTICA");

        btnUbicaciones.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnUbicaciones.setText("GESTIÓN DE UBICACIONES");
        btnUbicaciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbicacionesActionPerformed(evt);
            }
        });

        btnConexiones.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnConexiones.setText("GESTION DE CONEXIONES");
        btnConexiones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConexionesActionPerformed(evt);
            }
        });

        btnRutas.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnRutas.setText("CALCULO DE RUTAS");
        btnRutas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRutasActionPerformed(evt);
            }
        });

        btnRutas1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnRutas1.setText("ESTADÍSTICAS");
        btnRutas1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRutas1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(248, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 341, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(235, 235, 235))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnUbicaciones)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(btnRutas, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnConexiones, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnRutas1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(265, 265, 265))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel1)
                .addGap(43, 43, 43)
                .addComponent(btnUbicaciones, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(btnConexiones, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(btnRutas, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(btnRutas1, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(69, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUbicacionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbicacionesActionPerformed
        VentanaUbicaciones ventana = new VentanaUbicaciones(sistema, this);
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(this);
    }//GEN-LAST:event_btnUbicacionesActionPerformed

    private void btnConexionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConexionesActionPerformed
        VentanaConexiones ventana = new VentanaConexiones(sistema,this);
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(this);
    }//GEN-LAST:event_btnConexionesActionPerformed

    private void btnRutasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRutasActionPerformed
       VentanaRutas ventana = new VentanaRutas(sistema, this);
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(this);
    }//GEN-LAST:event_btnRutasActionPerformed

    private void btnRutas1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRutas1ActionPerformed
       VentanaEstadistica ventana = new VentanaEstadistica(sistema);
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(this);
    }//GEN-LAST:event_btnRutas1ActionPerformed

   public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConexiones;
    private javax.swing.JButton btnRutas;
    private javax.swing.JButton btnRutas1;
    private javax.swing.JButton btnUbicaciones;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
