
package views;

import Main.SistemaLogistica;
import arboles.NodoArbolGeneral;
import ubicacion.Ubicacion;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class VentanaUbicaciones extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaUbicaciones.class.getName());

  private SistemaLogistica sistema;
   private VentanaPrincipal ventanap;
  
    public VentanaUbicaciones(SistemaLogistica sistema, VentanaPrincipal ventanap) {
       this.sistema=sistema;
       this.ventanap=ventanap;
        initComponents();
        setLocationRelativeTo(null);
        setTitle("Gestión de Ubicaciones");
        actualizarTodo();
    }
    
     private void actualizarTodo() {
        actualizarCombos();
        actualizarTabla();
        actualizarArbol();
    }
    
    private void actualizarCombos() {
        comboPadre.removeAllItems();
        comboPadre.addItem("CUB");
        NodoArbolGeneral root = sistema.getArbolJerarquia().getRoot();
        if (root != null) {
            agregarNodosAlCombo(root);
        }
    }
    
    private void agregarNodosAlCombo(NodoArbolGeneral nodo) {
        if (nodo == null) return;
        if (!nodo.getCodigo().equals("CUB")) {
            comboPadre.addItem(nodo.getCodigo());
        }
        for (NodoArbolGeneral hijo : nodo.getHijos()) {
            agregarNodosAlCombo(hijo);
        }
    }
    
    private void actualizarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) tablaUbicaciones.getModel();
        modelo.setRowCount(0);
        NodoArbolGeneral root = sistema.getArbolJerarquia().getRoot();
        if (root != null) {
            agregarNodosTabla(root, "");
        }
    }
    
    private void agregarNodosTabla(NodoArbolGeneral nodo, String padre) {
        if (nodo == null) return;
        Ubicacion info = nodo.getInfo();
        DefaultTableModel modelo = (DefaultTableModel) tablaUbicaciones.getModel();
        modelo.addRow(new Object[]{info.getCodigo(), info.getNombre(), info.getTipos(), padre});
        for (NodoArbolGeneral hijo : nodo.getHijos()) {
            agregarNodosTabla(hijo, info.getCodigo());
        }
    }
    
    private void actualizarArbol() {
        areaArbol.setText("");
        NodoArbolGeneral root = sistema.getArbolJerarquia().getRoot();
        if (root != null) {
            areaArbol.setText(obtenerArbolTexto(root, 0));
        }
    }
    
    private String obtenerArbolTexto(NodoArbolGeneral nodo, int nivel) {
        if (nodo == null) return "";
        StringBuilder sb = new StringBuilder();
        String indent = "  ".repeat(nivel);
        sb.append(indent).append("└─ ").append(nodo.getInfo().getNombre())
          .append(" (").append(nodo.getCodigo()).append(")\n");
        for (NodoArbolGeneral hijo : nodo.getHijos()) {
            sb.append(obtenerArbolTexto(hijo, nivel + 1));
        }
        return sb.toString();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        comboPadre = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        comboTipo = new javax.swing.JComboBox<>();
        btnAgregar = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaUbicaciones = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        areaArbol = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(1000, 650));

        jLabel1.setText("Padre:");

        comboPadre.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "CUB" }));
        comboPadre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboPadreActionPerformed(evt);
            }
        });

        jLabel2.setText("Código:");

        txtCodigo.setPreferredSize(new java.awt.Dimension(150, 30));
        txtCodigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodigoActionPerformed(evt);
            }
        });

        jLabel3.setText("Nombre");

        txtNombre.setPreferredSize(new java.awt.Dimension(150, 30));
        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });

        jLabel4.setText("Tipo:");

        comboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "País", "Provincia", "Ciudad", "ALMACEN", "TIENDA" }));

        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        jButton2.setText("Modificar");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(comboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(comboPadre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(118, 118, 118)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(81, 81, 81)
                .addComponent(jLabel3)
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(comboPadre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(comboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29))
        );

        tablaUbicaciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Codigo", "Nombre", "Tipo"
            }
        ));
        jScrollPane1.setViewportView(tablaUbicaciones);

        areaArbol.setEditable(false);
        areaArbol.setColumns(20);
        areaArbol.setFont(new java.awt.Font("Monospaced", 0, 13)); // NOI18N
        areaArbol.setRows(5);
        jScrollPane2.setViewportView(areaArbol);

        jLabel5.setText("Buscar:");

        txtBuscar.setPreferredSize(new java.awt.Dimension(150, 30));

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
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
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 391, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(39, 39, 39)
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscar)
                        .addGap(171, 171, 171)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(60, 60, 60)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(54, 54, 54)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 396, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void comboPadreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboPadreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboPadreActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        String padre =comboPadre.getSelectedItem().toString();
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String tipo = comboTipo.getSelectedItem().toString();
        
        if(codigo.isEmpty() || nombre.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this, "Campos Codigo y Nombre Obligatorios (Deben estar llenos)");
            return;
        }
        
        if (sistema.agregarUbicacion(padre, codigo, nombre, tipo)){
            txtCodigo.setText ("");
            txtNombre.setText("");
            actualizarTodo();
            javax.swing.JOptionPane.showMessageDialog(this, "Ubicacion Agregada");
        }else{
            javax.swing.JOptionPane.showMessageDialog(this, "Error al Agregar Ubicación");
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
      String codigo= txtBuscar.getText().trim();
      if(codigo.isEmpty()){
          actualizarTabla();
          return;
      }
      ubicacion.Ubicacion encontrada =sistema.buscarPorCodigo(codigo);
      if(encontrada!= null){
          javax.swing.JOptionPane.showMessageDialog(this, "Encontrada "+ encontrada.getNombre());
      }else{
          javax.swing.JOptionPane.showMessageDialog(this, "No Encontrado");
      }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int row = tablaUbicaciones.getSelectedRow();
        if(row==-1){
            javax.swing.JOptionPane.showMessageDialog(this, "Seleccione una Ubicacion");
            return;
        }
        String codigo= (String) tablaUbicaciones.getValueAt(row, 0);
        int confirm =javax.swing.JOptionPane.showConfirmDialog(this, "Eiminar" + codigo+ "y todos sus hijos", "Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
        
        if(confirm== javax.swing.JOptionPane.YES_OPTION){
            NodoArbolGeneral nodo = sistema.getArbolJerarquia().buscarNodoCodigo(codigo);
    if (nodo != null && nodo.getPadre() != null) {
        nodo.getPadre().getHijos().remove(nodo);
    }
    
    
    Ubicacion ubicacionAEliminar = sistema.buscarPorCodigo(codigo);
    if (ubicacionAEliminar != null) {
        sistema.getIndiceUbicaciones().remove(ubicacionAEliminar);
    }
    
  
    sistema.getGrafoConexiones().eliminarVertice(codigo);
    
    actualizarTodo();
    JOptionPane.showMessageDialog(this, "Eliminado: " + codigo);
    }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        this.dispose();  // Cierra esta ventana
    if (ventanap != null) {
        ventanap.mostrarVentana();  // Muestra la principal
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
         int row = tablaUbicaciones.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Seleccione una ubicación para modificar");
        return;
    }
    
 
    String codigoActual = (String) tablaUbicaciones.getValueAt(row, 0);
    String nombreActual = (String) tablaUbicaciones.getValueAt(row, 1);
    String tipoActual = (String) tablaUbicaciones.getValueAt(row, 2);
    
   
    String nuevoCodigo = JOptionPane.showInputDialog(this, 
        "Código actual: " + codigoActual + "\nNuevo código (dejar vacío para no cambiar):",
        "Modificar Código",
        JOptionPane.QUESTION_MESSAGE);
    
    
    if (nuevoCodigo == null) return;
    
    String nuevoNombre = JOptionPane.showInputDialog(this,
        "Nombre actual: " + nombreActual + "\nNuevo nombre (dejar vacío para no cambiar):",
        "Modificar Nombre",
        JOptionPane.QUESTION_MESSAGE);
    
    if (nuevoNombre == null) return;
    
    
    String[] tipos = {"País", "Provincia", "Ciudad", "ALMACEN", "TIENDA"};
    int tipoIndex = JOptionPane.showOptionDialog(this,
        "Tipo actual: " + tipoActual + "\nSeleccione nuevo tipo:",
        "Modificar Tipo",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        tipos,
        tipos[0]);
    
    if (tipoIndex == -1) return;  // Si cancela
    String nuevoTipo = tipos[tipoIndex];
    
 
    boolean hayCambios = false;
    if (!nuevoCodigo.trim().isEmpty() && !nuevoCodigo.equals(codigoActual)) hayCambios = true;
    if (!nuevoNombre.trim().isEmpty() && !nuevoNombre.equals(nombreActual)) hayCambios = true;
    if (!nuevoTipo.equals(tipoActual)) hayCambios = true;
    
    if (!hayCambios) {
        JOptionPane.showMessageDialog(this, "No hay cambios para modificar");
        return;
    }
    
    
    if (nuevoCodigo.trim().isEmpty()) nuevoCodigo = codigoActual;
    if (nuevoNombre.trim().isEmpty()) nuevoNombre = nombreActual;
    
    
    StringBuilder mensaje = new StringBuilder();
    mensaje.append("¿Modificar ubicación?\n\n");
    mensaje.append("Código: ").append(codigoActual).append(" → ").append(nuevoCodigo).append("\n");
    mensaje.append("Nombre: ").append(nombreActual).append(" → ").append(nuevoNombre).append("\n");
    mensaje.append("Tipo: ").append(tipoActual).append(" → ").append(nuevoTipo);
    
    int confirm = JOptionPane.showConfirmDialog(this, 
        mensaje.toString(), 
        "Confirmar Modificación", 
        JOptionPane.YES_NO_OPTION);
    
    if (confirm != JOptionPane.YES_OPTION) return;
    
    
    boolean exito = sistema.modificarUbicacion(codigoActual, nuevoCodigo, nuevoNombre, nuevoTipo);
    
    if (exito) {
        actualizarTodo();
        JOptionPane.showMessageDialog(this, "✅ Ubicación modificada correctamente");
    } else {
        JOptionPane.showMessageDialog(this, "❌ Error al modificar la ubicación");
    }
    }//GEN-LAST:event_jButton2ActionPerformed

   
    public static void main(String args[]) {
     java.awt.EventQueue.invokeLater(() -> {
        SistemaLogistica sistema = new SistemaLogistica();
        VentanaPrincipal principal = new VentanaPrincipal(sistema); 
        new VentanaUbicaciones(sistema, principal).setVisible(true);  
    });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaArbol;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JComboBox<String> comboPadre;
    private javax.swing.JComboBox<String> comboTipo;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tablaUbicaciones;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
