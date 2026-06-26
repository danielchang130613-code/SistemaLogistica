package views;


import Main.SistemaLogistica;
import javax.swing.JOptionPane;


public class VentanaConexiones extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaConexiones.class.getName());

   private SistemaLogistica sistema;
   private VentanaPrincipal ventanap;
   
    public VentanaConexiones(SistemaLogistica sistema, VentanaPrincipal ventanap) {
        this.sistema=sistema;
        this.ventanap=ventanap;
        initComponents();
        setLocationRelativeTo(null);
        actualizarTodo();
    }
   private void actualizarTodo() {
        actualizarCombos();
        actualizarTabla();
    }
    
    private void actualizarCombos() {
        comboOrigen.removeAllItems();
        comboDestino.removeAllItems();
        
        java.util.List<String> vertices = sistema.getGrafoConexiones().getVertices();
        for (String v : vertices) {
            comboOrigen.addItem(v);
            comboDestino.addItem(v);
        }
    }
    
    private void actualizarTabla() {
        javax.swing.table.DefaultTableModel modelo =  (javax.swing.table.DefaultTableModel) jTable1.getModel();
        modelo.setRowCount(0);
        
        grafo.GrafoMatrizAdyacencia grafo = sistema.getGrafoConexiones();
        java.util.List<String> vertices = grafo.getVertices();
        
        for (int i = 0; i < vertices.size(); i++) {
            for (int j = i + 1; j < vertices.size(); j++) {
                int peso = grafo.getPeso(vertices.get(i), vertices.get(j));
                if (peso > 0 && peso != Integer.MAX_VALUE) {
                    modelo.addRow(new Object[]{
                        vertices.get(i), 
                        vertices.get(j), 
                        (double) peso
                    });
                }
            }
        }
    }
     private double getDoubleFromTable(int row, int col) {
        Object value = jTable1.getValueAt(row, col);
        if (value == null) return 0.0;
        
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        }
        
        try {
            return Double.parseDouble(value.toString());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        comboOrigen = new javax.swing.JComboBox<>();
        comboDestino = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtDistancia = new javax.swing.JTextField();
        btnConectar = new javax.swing.JButton();
        tablaConexiones = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnMostrarMatriz = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        areaMatriz = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gestión de Conexiones");
        setSize(new java.awt.Dimension(900, 600));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Agregar Conexion"));

        jLabel1.setText("Origen");

        jLabel2.setText("Destino");

        comboOrigen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        comboDestino.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel3.setText("Distancia (Km)");

        txtDistancia.setText("0.0");
        txtDistancia.setPreferredSize(new java.awt.Dimension(150, 30));

        btnConectar.setText("Conectar");
        btnConectar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConectarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(comboOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(158, 158, 158)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(comboDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtDistancia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 302, Short.MAX_VALUE)
                .addComponent(btnConectar, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(135, 135, 135))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(comboOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtDistancia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConectar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Origen", "Destino", "Distancia"
            }
        ));
        tablaConexiones.setViewportView(jTable1);

        btnMostrarMatriz.setText("Mostrar Matriz de Adyacencia");
        btnMostrarMatriz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarMatrizActionPerformed(evt);
            }
        });

        areaMatriz.setColumns(20);
        areaMatriz.setRows(5);
        jScrollPane2.setViewportView(areaMatriz);

        jButton1.setText("Volver");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Modificar Conexion");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(tablaConexiones))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(289, 289, 289)
                        .addComponent(btnMostrarMatriz, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(78, 78, 78))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 829, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(159, 159, 159)
                        .addComponent(jButton2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13)
                .addComponent(jButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tablaConexiones, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnMostrarMatriz, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnConectarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConectarActionPerformed
        String origen=comboOrigen.getSelectedItem().toString();
        String destino=comboDestino.getSelectedItem().toString();
        double distancia;
        
        try {
            distancia = Double.parseDouble(txtDistancia.getText().trim());
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Distancia no Valida");
            return;
        }
        if(origen.equals(destino)){
            javax.swing.JOptionPane.showMessageDialog(this, "Origen y Destino no pueden ser los mismos");
            return;
        }
        
      sistema.agregarConexion(origen, destino, distancia);
    actualizarTodo();
    javax.swing.JOptionPane.showMessageDialog(this, "Conexion Agregada");
    }//GEN-LAST:event_btnConectarActionPerformed

    private void btnMostrarMatrizActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMostrarMatrizActionPerformed
        grafo.GrafoMatrizAdyacencia grafo = sistema.getGrafoConexiones();
        java.util.List<String> vertices = grafo.getVertices();
        
        StringBuilder sb = new StringBuilder();
        sb.append("MATRIZ DE ADYACENCIA\n");
        sb.append("=".repeat(40)).append("\n\n");
        
        sb.append("      ");
        for (String v : vertices) {
            sb.append(String.format("%-8s", v));
        }
        sb.append("\n");
        
        for (int i = 0; i < vertices.size(); i++) {
            sb.append(String.format("%-6s", vertices.get(i)));
            for (int j = 0; j < vertices.size(); j++) {
                int peso = grafo.getPeso(vertices.get(i), vertices.get(j));
                if (peso == Integer.MAX_VALUE || peso == 0) {
                    sb.append(String.format("%-8s", "0"));
                } else {
                    sb.append(String.format("%-8s", peso));
                }
            }
            sb.append("\n");
        }
        
        areaMatriz.setText(sb.toString());
    

    }//GEN-LAST:event_btnMostrarMatrizActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         this.dispose(); 
    if (ventanap != null) {
        ventanap.mostrarVentana();  
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
     int row = jTable1.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una conexión para modificar");
            return;
        }
        
        String origen = (String) jTable1.getValueAt(row, 0);
        String destino = (String) jTable1.getValueAt(row, 1);
        
        // ✅ Usar el método auxiliar
        double distanciaActual = getDoubleFromTable(row, 2);
        
        // Solicitar nueva distancia
        String input = JOptionPane.showInputDialog(this, 
            "Distancia actual: " + distanciaActual + " km\nNueva distancia (km):",
            "Modificar Conexión",
            JOptionPane.QUESTION_MESSAGE);
        
        if (input == null) return;
        
        try {
            double nuevaDistancia = Double.parseDouble(input.trim());
            if (nuevaDistancia <= 0) {
                JOptionPane.showMessageDialog(this, "La distancia debe ser mayor a 0");
                return;
            }
            
            // Aquí necesitas implementar el método en SistemaLogistica
            boolean exito = sistema.modificarConexion(origen, destino, nuevaDistancia);
            
            if (exito) {
                actualizarTodo();
                JOptionPane.showMessageDialog(this, "✅ Conexión modificada correctamente");
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al modificar la conexión");
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Distancia no válida");
        }
    }//GEN-LAST:event_jButton2ActionPerformed

   
    public static void main(String args[]) {
       
    java.awt.EventQueue.invokeLater(() -> {
        SistemaLogistica sistema = new SistemaLogistica();
        VentanaPrincipal principal = new VentanaPrincipal(sistema);
        new VentanaConexiones(sistema, principal).setVisible(true);
    });

}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaMatriz;
    private javax.swing.JButton btnConectar;
    private javax.swing.JButton btnMostrarMatriz;
    private javax.swing.JComboBox<String> comboDestino;
    private javax.swing.JComboBox<String> comboOrigen;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JScrollPane tablaConexiones;
    private javax.swing.JTextField txtDistancia;
    // End of variables declaration//GEN-END:variables
}