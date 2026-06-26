
package views;

import Main.SistemaLogistica;
import arboles.NodoArbolGeneral;
import grafo.GrafoMatrizAdyacencia;
import ubicacion.Ubicacion;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

public class VentanaEstadistica extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaEstadistica.class.getName());

    private SistemaLogistica sistema;
    private VentanaPrincipal ventanap;
    
    
    public VentanaEstadistica(SistemaLogistica sistema) {
        this.sistema=sistema;
        this.ventanap = ventanap;
        initComponents();
        setTitle("Estadisticas del Sistema");
        setLocationRelativeTo(null);
        actualizarEstadisticas();
    }

    private void actualizarEstadisticas() {
        StringBuilder sb = new StringBuilder();
        
        sb.append(" ESTADÍSTICAS DEL SISTEMA\n");
        sb.append("=".repeat(50)).append("\n\n");
        
        
        int totalUbicaciones = sistema.contarUbicaciones();
        int altura = sistema.getArbolJerarquia().getAltura();
        int conexiones = contarConexiones(sistema.getGrafoConexiones());
        
        sb.append(" Total ubicaciones: ").append(totalUbicaciones).append("\n");
        sb.append(" Profundidad del árbol: ").append(altura).append("\n");
        sb.append(" Total conexiones: ").append(conexiones).append("\n\n");
        
        
        NodoArbolGeneral root = sistema.getArbolJerarquia().getRoot();
        int paises = 0, provincias = 0, almacenes = 0, tiendas = 0;
        
        if (root != null) {
            paises = contarPorTipo(root, "Pais");
            provincias = contarPorTipo(root, "Provincia");
            almacenes = contarPorTipo(root, "ALMACEN");
            tiendas = contarPorTipo(root, "TIENDA");
        }
        
        sb.append(" Distribución:\n");
        sb.append("   Países: ").append(paises)
          .append("  |  Provincias: ").append(provincias)
          .append("  |  Almacenes: ").append(almacenes)
          .append("  |  Tiendas: ").append(tiendas).append("\n\n");
        
      
        sb.append(" Conexiones:\n");
        GrafoMatrizAdyacencia grafo = sistema.getGrafoConexiones();
        java.util.List<String> vertices = grafo.getVertices();
        
        if (vertices.isEmpty()) {
            sb.append("   (Sin conexiones)\n");
        } else {
            for (int i = 0; i < vertices.size(); i++) {
                for (int j = i + 1; j < vertices.size(); j++) {
                    int peso = grafo.getPeso(vertices.get(i), vertices.get(j));
                    if (peso > 0 && peso != Integer.MAX_VALUE) {
                        sb.append("   ").append(vertices.get(i))
                          .append(" ↔ ").append(vertices.get(j))
                          .append(" (").append(peso).append(" km)\n");
                    }
                }
            }
        }
        
        areaEstadisticas.setText(sb.toString());
    }
    
  
    
    private int contarPorTipo(NodoArbolGeneral nodo, String tipo) {
        if (nodo == null) return 0;
        int count = 0;
        if (nodo.getInfo().getTipos().equals(tipo)) {
            count++;
        }
        for (NodoArbolGeneral hijo : nodo.getHijos()) {
            count += contarPorTipo(hijo, tipo);
        }
        return count;
    }
    
    private int contarConexiones(GrafoMatrizAdyacencia grafo) {
        java.util.List<String> vertices = grafo.getVertices();
        int count = 0;
        for (int i = 0; i < vertices.size(); i++) {
            for (int j = i + 1; j < vertices.size(); j++) {
                int peso = grafo.getPeso(vertices.get(i), vertices.get(j));
                if (peso > 0 && peso != Integer.MAX_VALUE) {
                    count++;
                }
            }
        }
        return count;
    }
    

    
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        areaEstadisticas = new javax.swing.JTextArea();
        btnActualizar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Estadisticas");

        areaEstadisticas.setColumns(20);
        areaEstadisticas.setRows(5);
        jScrollPane1.setViewportView(areaEstadisticas);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        jButton1.setText("Volver");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(262, Short.MAX_VALUE)
                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(130, 130, 130)
                .addComponent(jButton1)
                .addGap(47, 47, 47))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
       actualizarEstadisticas();
       JOptionPane.showMessageDialog(this, "Actualizado");
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         this.dispose();  
    if (ventanap != null) {
        ventanap.mostrarVentana();  
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
  java.awt.EventQueue.invokeLater(() -> {
    SistemaLogistica sistema = new SistemaLogistica();
    new VentanaEstadistica(sistema).setVisible(true);
});
  }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaEstadisticas;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
