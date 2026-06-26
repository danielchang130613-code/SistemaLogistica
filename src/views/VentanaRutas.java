
package views;

import Main.SistemaLogistica;


public class VentanaRutas extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaRutas.class.getName());

    private SistemaLogistica sistema;
    private VentanaPrincipal ventanap;
    public VentanaRutas(SistemaLogistica sistema, VentanaPrincipal ventanap) {
        this.sistema=sistema;
        this.ventanap=ventanap;
        initComponents();
        setLocationRelativeTo(null);
        actualizarCombos();
    }
   private void actualizarCombos() {
        comboOrigenRuta.removeAllItems();
        comboDestinoRuta.removeAllItems();
        
        java.util.List<String> vertices = sistema.getGrafoConexiones().getVertices();
        for (String v : vertices) {
            comboOrigenRuta.addItem(v);
            comboDestinoRuta.addItem(v);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        comboOrigenRuta = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        comboDestinoRuta = new javax.swing.JComboBox<>();
        btnCalcularRuta = new javax.swing.JButton();
        btnBFS = new javax.swing.JButton();
        btnDFS = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        areaResultado = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Calculo de Rutas");
        setSize(new java.awt.Dimension(800, 500));

        jLabel1.setText("Origen:");

        comboOrigenRuta.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel2.setText("Destino:");

        comboDestinoRuta.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnCalcularRuta.setText("Calcular Ruta");
        btnCalcularRuta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalcularRutaActionPerformed(evt);
            }
        });

        btnBFS.setText("BFS");
        btnBFS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBFSActionPerformed(evt);
            }
        });

        btnDFS.setText("DFS");
        btnDFS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDFSActionPerformed(evt);
            }
        });

        areaResultado.setColumns(20);
        areaResultado.setRows(5);
        jScrollPane1.setViewportView(areaResultado);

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
                .addGap(80, 80, 80)
                .addComponent(btnCalcularRuta, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnBFS)
                .addGap(165, 165, 165)
                .addComponent(btnDFS)
                .addGap(120, 120, 120))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(comboOrigenRuta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(comboDestinoRuta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 720, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(54, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(89, 89, 89))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboOrigenRuta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboDestinoRuta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCalcularRuta, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBFS, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDFS, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCalcularRutaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularRutaActionPerformed
       String origen = comboOrigenRuta.getSelectedItem().toString();
       String destino = comboDestinoRuta.getSelectedItem().toString();
       
       grafo.GrafoMatrizAdyacencia.DijkstraResult resultado= sistema.getGrafoConexiones().dijkstra(origen, destino);
       StringBuilder sb = new StringBuilder();
       sb.append("Ruta Mas Corta");
       sb.append("=".repeat(40)).append("\n\n");
       
       
       if(resultado.hasPath()){
            sb.append("Origen:").append(origen).append("\n");
            sb.append("Destino:").append(destino).append("\n");
            sb.append("Ruta:").append(String.join("->", resultado.getPath())).append("\n");
            
            sb.append("DIstancia Total:").append(resultado.getTotalDistance()).append("km\n\n");
            
      
       }else {
           sb.append("Error").append(resultado.getError());
       }
          areaResultado.setText(sb.toString());
    }//GEN-LAST:event_btnCalcularRutaActionPerformed

    private void btnBFSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBFSActionPerformed
       String inicio =comboOrigenRuta.getSelectedItem().toString();
       java.util.List<String> resultado =sistema.getGrafoConexiones().bfs(inicio);
       
       StringBuilder sb = new StringBuilder();
       sb.append("Recorrido BFS desde").append(inicio).append("\n");
       sb.append("=".repeat(40)).append("\n");
       sb.append(String.join("->", resultado));
       areaResultado.setText(sb.toString());
    }//GEN-LAST:event_btnBFSActionPerformed

    private void btnDFSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDFSActionPerformed
          String inicio =comboOrigenRuta.getSelectedItem().toString();
       java.util.List<String> resultado =sistema.getGrafoConexiones().dfs(inicio);
       
       StringBuilder sb = new StringBuilder();
       sb.append("Recorrido DFS desde").append(inicio).append("\n");
       sb.append("=".repeat(40)).append("\n");
       sb.append(String.join("->", resultado));
       areaResultado.setText(sb.toString());
    }//GEN-LAST:event_btnDFSActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       this.dispose(); 
    if (ventanap != null) {
        ventanap.mostrarVentana(); 
    }
    }//GEN-LAST:event_jButton1ActionPerformed

   
    public static void main(String args[]) {
     java.awt.EventQueue.invokeLater(() -> {
        SistemaLogistica sistema = new SistemaLogistica();
        VentanaPrincipal principal = new VentanaPrincipal(sistema);
        new VentanaConexiones(sistema, principal).setVisible(true);
    });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaResultado;
    private javax.swing.JButton btnBFS;
    private javax.swing.JButton btnCalcularRuta;
    private javax.swing.JButton btnDFS;
    private javax.swing.JComboBox<String> comboDestinoRuta;
    private javax.swing.JComboBox<String> comboOrigenRuta;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
