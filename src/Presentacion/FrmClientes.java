package Presentacion;

import Datos.DCliente;
import Entidades.ECliente;
import Presentacion.FrmDirecciones;
import Presentacion.FrmTelefonos;
import Util.ItemCombo;
import Util.Sesion;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class FrmClientes extends javax.swing.JFrame {

    private final DCliente dCliente = new DCliente();
    private DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> sorter;
    private List<ECliente> lista = new ArrayList<>();   // misma posición que las filas del modelo
    private List<ItemCombo> tipos = new ArrayList<>();  // misma posición que los items del combo
    private boolean esAdmin = false;
 
    public FrmClientes() {
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE); // cierra solo esta ventana
 
        if (!Sesion.getInstance().tienePermiso("GESTIONAR_CLIENTES")) {
            JOptionPane.showMessageDialog(this, "Su rol no tiene permiso para gestionar clientes.");
            SwingUtilities.invokeLater(this::dispose);
            return;
        }
        esAdmin = Sesion.getInstance().esRol("Administrador");
 
        txtId.setEditable(false);
        cboTipoDoc.setModel(new DefaultComboBoxModel<>(new String[]{"DNI", "RUC", "CE"}));
 
        configurarTabla();
        cargarTiposCliente();
        cargarClientes();
        modoEdicion(false);
 
        btnNuevo.addActionListener(e -> limpiar());
        btnRegistrar.addActionListener(e -> registrar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> darDeBaja());
        btnCerrar.addActionListener(e -> dispose());
        btnTelefonos.addActionListener(e -> abrirTelefonos());
        btnDirecciones.addActionListener(e -> abrirDirecciones());

 
        tblClientes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarFila();
            }
        });
 
        txtBuscar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrar();
            }
 
            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrar();
            }
 
            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrar();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        cboTipoCliente = new javax.swing.JComboBox<>();
        cboTipoDoc = new javax.swing.JComboBox<>();
        txtDocumento = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtCorreo = new javax.swing.JTextField();
        btnNuevo = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        txtBuscar = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        txtId = new javax.swing.JTextField();
        btnTelefonos = new javax.swing.JButton();
        btnDirecciones = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cboTipoCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Natural", "Empresa", " " }));
        cboTipoCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTipoClienteActionPerformed(evt);
            }
        });

        cboTipoDoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "DNI", "RUC" }));

        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });

        btnNuevo.setBackground(new java.awt.Color(153, 204, 255));
        btnNuevo.setText("Nuevo");

        btnRegistrar.setBackground(new java.awt.Color(153, 204, 255));
        btnRegistrar.setText("Registrar");

        btnActualizar.setBackground(new java.awt.Color(153, 204, 255));
        btnActualizar.setText("Actualizar");

        btnEliminar.setBackground(new java.awt.Color(255, 255, 204));
        btnEliminar.setText("Dar de baja");

        btnCerrar.setBackground(new java.awt.Color(204, 0, 0));
        btnCerrar.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        btnCerrar.setText("Cerrar");

        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblClientes);

        txtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdActionPerformed(evt);
            }
        });

        btnTelefonos.setBackground(new java.awt.Color(153, 255, 102));
        btnTelefonos.setText("Telefonos");

        btnDirecciones.setBackground(new java.awt.Color(153, 255, 102));
        btnDirecciones.setText("Direcciones");

        jLabel1.setText("ID:");

        jLabel2.setText("DOCUMENTO:");

        jLabel3.setText("BUSCAR (NOMBRE O DOCUMENTO):");

        jLabel4.setText("CORREO:");

        jLabel5.setText("NOMBRE:");

        jLabel6.setText(" TIPO DE DOCUMENTO:");

        jLabel7.setText("TIPO DE CLIENTE:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(btnNuevo)
                .addGap(51, 51, 51)
                .addComponent(btnRegistrar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addComponent(btnActualizar)
                .addGap(47, 47, 47))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(cboTipoCliente, 0, 115, Short.MAX_VALUE)
                                .addComponent(cboTipoDoc, 0, 115, Short.MAX_VALUE)
                                .addComponent(txtId))
                            .addComponent(txtDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel5)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombre)
                            .addComponent(txtCorreo))))
                .addGap(24, 24, 24))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtBuscar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(75, 75, 75)
                                .addComponent(btnEliminar)
                                .addGap(40, 40, 40)
                                .addComponent(btnCerrar))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(77, 77, 77)
                                .addComponent(btnTelefonos)
                                .addGap(36, 36, 36)
                                .addComponent(btnDirecciones))
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboTipoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboTipoDoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevo)
                    .addComponent(btnRegistrar)
                    .addComponent(btnActualizar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEliminar)
                    .addComponent(btnCerrar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDirecciones)
                    .addComponent(btnTelefonos))
                .addGap(12, 12, 12))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void cboTipoClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTipoClienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboTipoClienteActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmClientes().setVisible(true);
            }
        });
    }

     private void configurarTabla() {
        modelo = new DefaultTableModel(
                new Object[]{"ID", "Tipo", "Nombre", "T. Doc", "Documento", "Correo", "Registro", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false; // la tabla es solo de lectura
            }
        };
        tblClientes.setModel(modelo);
        tblClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        sorter = new TableRowSorter<>(modelo);
        tblClientes.setRowSorter(sorter);
    }
 
    private void cargarTiposCliente() {
        try {
            tipos = dCliente.listarTiposCliente();
            cboTipoCliente.removeAllItems();
            for (ItemCombo item : tipos) {
                cboTipoCliente.addItem(item.getTexto());
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }
 
    private void cargarClientes() {
        try {
            lista = dCliente.listarClientes();
            modelo.setRowCount(0);
            for (ECliente c : lista) {
                modelo.addRow(new Object[]{
                    c.getIdcliente(), c.getTipoCliente(), c.getNombre(), c.getTipoDocumento(),
                    c.getDocumento(), c.getCorreo(), c.getFecha(), c.getEstado()});
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }
 
    private void seleccionarFila() {
        int fila = tblClientes.getSelectedRow();
        if (fila < 0) {
            return;
        }
        ECliente c = lista.get(tblClientes.convertRowIndexToModel(fila));
        txtId.setText(String.valueOf(c.getIdcliente()));
        txtNombre.setText(c.getNombre());
        txtDocumento.setText(c.getDocumento());
        txtCorreo.setText(c.getCorreo() == null ? "" : c.getCorreo());
        cboTipoDoc.setSelectedItem(c.getTipoDocumento());
        for (int i = 0; i < tipos.size(); i++) {
            if (tipos.get(i).getId() == c.getIdTipoCliente()) {
                cboTipoCliente.setSelectedIndex(i);
                break;
            }
        }
        modoEdicion(true);
    }
 
    
    private void modoEdicion(boolean editando) {
        btnRegistrar.setEnabled(!editando);
        btnActualizar.setEnabled(editando);
        btnEliminar.setEnabled(editando && esAdmin);
        if (!esAdmin) {
            btnEliminar.setToolTipText("Solo el Administrador puede dar de baja clientes");
        }
    }
 
    private void limpiar() {
        txtId.setText("");
        txtNombre.setText("");
        txtDocumento.setText("");
        txtCorreo.setText("");
        if (cboTipoCliente.getItemCount() > 0) {
            cboTipoCliente.setSelectedIndex(0);
        }
        cboTipoDoc.setSelectedIndex(0);
        tblClientes.clearSelection();
        modoEdicion(false);
        txtNombre.requestFocus();
    }
 
    private ECliente leerFormulario() {
        String nombre = txtNombre.getText().trim();
        String documento = txtDocumento.getText().trim();
        String correo = txtCorreo.getText().trim();
 
        if (cboTipoCliente.getSelectedIndex() < 0) {
            aviso("Seleccione el tipo de cliente.");
            return null;
        }
        if (nombre.isEmpty()) {
            aviso("Ingrese el nombre del cliente.");
            txtNombre.requestFocus();
            return null;
        }
        if (documento.isEmpty()) {
            aviso("Ingrese el número de documento.");
            txtDocumento.requestFocus();
            return null;
        }
        if (!correo.isEmpty() && !correo.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            aviso("El correo no tiene un formato válido.");
            txtCorreo.requestFocus();
            return null;
        }
 
        ECliente c = new ECliente();
        c.setIdTipoCliente(tipos.get(cboTipoCliente.getSelectedIndex()).getId());
        c.setNombre(nombre);
        c.setTipoDocumento((String) cboTipoDoc.getSelectedItem());
        c.setDocumento(documento);
        c.setCorreo(correo.isEmpty() ? null : correo);
        if (!txtId.getText().isEmpty()) {
            c.setIdcliente(Integer.parseInt(txtId.getText()));
        }
        return c;
    }
 
    private void registrar() {
        ECliente c = leerFormulario();
        if (c == null) {
            return;
        }
        try {
            mostrarResultado(dCliente.registrar(c));
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }
 
    private void actualizar() {
        if (txtId.getText().isEmpty()) {
            aviso("Seleccione un cliente de la tabla.");
            return;
        }
        ECliente c = leerFormulario();
        if (c == null) {
            return;
        }
        try {
            mostrarResultado(dCliente.actualizar(c));
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }
 
    private void darDeBaja() {
        if (!esAdmin) { // doble seguridad, aunque el botón ya está desactivado
            aviso("Solo el Administrador puede dar de baja clientes.");
            return;
        }
        if (txtId.getText().isEmpty()) {
            aviso("Seleccione un cliente de la tabla.");
            return;
        }
        int r = JOptionPane.showConfirmDialog(this,
                "¿Dar de baja al cliente " + txtNombre.getText() + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            mostrarResultado(dCliente.eliminar(Integer.parseInt(txtId.getText())));
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }
 
    private void mostrarResultado(String mensaje) {
        boolean ok = mensaje != null && mensaje.contains("correctamente");
        JOptionPane.showMessageDialog(this, mensaje,
                ok ? "Listo" : "Aviso",
                ok ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
        if (ok) {
            cargarClientes();
            limpiar();
        }
    }
 
    private void filtrar() {
        String t = txtBuscar.getText().trim();
        if (t.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            // busca en la columna 2 (Nombre) y la 4 (Documento)
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(t), 2, 4));
        }
    }
 
    private void aviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }
 
    private void errorBD(SQLException ex) {
        String estado = ex.getSQLState();
        if (estado != null && !"45000".equals(estado)) {
            aviso("No se pudo conectar con la base de datos. Revise que MySQL esté encendido en XAMPP.");
        } else {
            aviso(ex.getMessage());
        }
    }
        
    private ECliente clienteSeleccionado() {
        int fila = tblClientes.getSelectedRow();
        if (fila < 0) {
            aviso("Seleccione un cliente de la tabla.");
            return null;
        }
        ECliente c = lista.get(tblClientes.convertRowIndexToModel(fila));
        if (!"ACTIVO".equals(c.getEstado())) {
            aviso("El cliente está INACTIVO.");
            return null;
        }
        return c;
    }

    private void abrirTelefonos() {
        ECliente c = clienteSeleccionado();
        if (c != null) {
            new FrmTelefonos(c.getIdcliente(), c.getNombre()).setVisible(true);
        }
    }

    private void abrirDirecciones() {
        ECliente c = clienteSeleccionado();
        if (c != null) {
            new FrmDirecciones(c.getIdcliente(), c.getNombre()).setVisible(true);
        }
    }

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnDirecciones;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnTelefonos;
    private javax.swing.JComboBox<String> cboTipoCliente;
    private javax.swing.JComboBox<String> cboTipoDoc;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDocumento;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables

}