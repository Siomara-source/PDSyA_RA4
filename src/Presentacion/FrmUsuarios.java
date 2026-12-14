package Presentacion;

import Datos.DGestionUsuario;
import Util.ItemCombo;
import Util.Sesion;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class FrmUsuarios extends javax.swing.JFrame {

    private final DGestionUsuario dUsuario = new DGestionUsuario();
    private DefaultTableModel modelo;
    private List<Object[]> filas = new ArrayList<>();
    private List<ItemCombo> roles = new ArrayList<>();

    public FrmUsuarios() {
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        if (!Sesion.getInstance().tienePermiso("GESTIONAR_USUARIOS")) {
            JOptionPane.showMessageDialog(this, "Su rol no tiene permiso para gestionar usuarios.");
            SwingUtilities.invokeLater(this::dispose);
            return;
        }

        txtId.setEditable(false);
        modelo = new DefaultTableModel(
                new Object[]{"ID", "Usuario", "Nombre completo", "Teléfono", "Rol", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tblUsuarios.setModel(modelo);
        tblUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        cargarRoles();
        cargarUsuarios();
        modoEdicion(false);

        btnNuevo.addActionListener(e -> limpiar());
        btnRegistrar.addActionListener(e -> registrar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEstado.addActionListener(e -> cambiarEstado());
        btnClave.addActionListener(e -> cambiarClave());
        btnCerrar.addActionListener(e -> dispose());
        tblUsuarios.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarFila();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        txtId = new javax.swing.JTextField();
        txtUsuario = new javax.swing.JTextField();
        txtClave = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cboRol = new javax.swing.JComboBox<>();
        btnNuevo = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEstado = new javax.swing.JButton();
        btnClave = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();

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

        jLabel1.setText("ID:");

        jLabel2.setText("USUARIO:");

        jLabel3.setText("CONTRASEÑA:");

        jLabel4.setText("NOMBRE COMPLETO:");

        jLabel5.setText("TELEFONO:");

        btnNuevo.setBackground(new java.awt.Color(153, 204, 255));
        btnNuevo.setText("Nuevo");

        btnRegistrar.setBackground(new java.awt.Color(153, 204, 255));
        btnRegistrar.setText("Registrar");

        btnActualizar.setBackground(new java.awt.Color(153, 204, 255));
        btnActualizar.setText("Actualizar");

        btnEstado.setBackground(new java.awt.Color(153, 204, 255));
        btnEstado.setText("Activar/Desactivar");

        btnClave.setBackground(new java.awt.Color(153, 204, 255));
        btnClave.setText("Cambiar Contraseña");
        btnClave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClaveActionPerformed(evt);
            }
        });

        btnCerrar.setBackground(new java.awt.Color(204, 0, 0));
        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrar.setText("Cerrar");

        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblUsuarios);

        jLabel6.setText("ROL:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnNuevo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnRegistrar)
                                .addGap(65, 65, 65)
                                .addComponent(btnActualizar))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel5)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(7, 7, 7)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(jLabel6)
                                        .addGap(18, 18, 18)
                                        .addComponent(cboRol, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(txtNombre)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 5, Short.MAX_VALUE)))
                        .addGap(16, 16, 16))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(btnEstado)
                        .addGap(41, 41, 41)
                        .addComponent(btnClave))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(157, 157, 157)
                        .addComponent(btnCerrar)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtUsuario, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel1)
                        .addComponent(jLabel2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboRol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevo)
                    .addComponent(btnRegistrar)
                    .addComponent(btnActualizar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEstado)
                    .addComponent(btnClave))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCerrar)
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnClaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClaveActionPerformed
    }//GEN-LAST:event_btnClaveActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmUsuarios().setVisible(true);
            }
        });
    }

        private void cargarRoles() {
        try {
            roles = dUsuario.listarRoles();
            cboRol.removeAllItems();
            for (ItemCombo r : roles) {
                cboRol.addItem(r.getTexto());
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void cargarUsuarios() {
        try {
            filas = dUsuario.listarUsuarios();
            modelo.setRowCount(0);
            for (Object[] f : filas) {
                modelo.addRow(new Object[]{f[0], f[1], f[2], f[3], f[4], f[5]});
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void seleccionarFila() {
        int fila = tblUsuarios.getSelectedRow();
        if (fila < 0) {
            return;
        }
        Object[] f = filas.get(fila);
        txtId.setText(String.valueOf(f[0]));
        txtUsuario.setText((String) f[1]);
        txtNombre.setText((String) f[2]);
        txtTelefono.setText(f[3] == null ? "" : (String) f[3]);
        txtClave.setText("");
        for (int i = 0; i < roles.size(); i++) {
            if (roles.get(i).getId() == ((Number) f[6]).intValue()) {
                cboRol.setSelectedIndex(i);
                break;
            }
        }
        btnEstado.setText("ACTIVO".equals(f[5]) ? "Desactivar" : "Activar");
        modoEdicion(true);
    }

    private void modoEdicion(boolean editando) {
        btnRegistrar.setEnabled(!editando);
        btnActualizar.setEnabled(editando);
        btnEstado.setEnabled(editando);
        btnClave.setEnabled(editando);
        txtUsuario.setEditable(!editando); // el nombre de usuario no se cambia
    }

    private void limpiar() {
        txtId.setText("");
        txtUsuario.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtClave.setText("");
        if (cboRol.getItemCount() > 0) {
            cboRol.setSelectedIndex(0);
        }
        tblUsuarios.clearSelection();
        btnEstado.setText("Activar / Desactivar");
        modoEdicion(false);
        txtUsuario.requestFocus();
    }

    private void registrar() {
        String usuario = txtUsuario.getText().trim();
        String nombre = txtNombre.getText().trim();
        String clave = new String(txtClave.getPassword());
        if (usuario.isEmpty() || nombre.isEmpty() || clave.isEmpty()) {
            aviso("Complete usuario, nombre completo y contraseña.");
            return;
        }
        if (cboRol.getSelectedIndex() < 0) {
            aviso("Seleccione el rol.");
            return;
        }
        try {
            mostrarResultado(dUsuario.registrar(usuario, clave, nombre, txtTelefono.getText().trim(),
                    roles.get(cboRol.getSelectedIndex()).getId()));
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void actualizar() {
        if (txtId.getText().isEmpty()) {
            aviso("Seleccione un usuario de la tabla.");
            return;
        }
        try {
            mostrarResultado(dUsuario.actualizar(Integer.parseInt(txtId.getText()), txtNombre.getText().trim(),
                    txtTelefono.getText().trim(), roles.get(cboRol.getSelectedIndex()).getId()));
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void cambiarEstado() {
        int fila = tblUsuarios.getSelectedRow();
        if (fila < 0) {
            aviso("Seleccione un usuario de la tabla.");
            return;
        }
        int id = ((Number) filas.get(fila)[0]).intValue();
        if (id == Sesion.getInstance().getUsuario().getIdUsuario()) {
            aviso("No puede desactivar su propia cuenta mientras tiene la sesión iniciada.");
            return;
        }
        String nuevo = "ACTIVO".equals(filas.get(fila)[5]) ? "INACTIVO" : "ACTIVO";
        int r = JOptionPane.showConfirmDialog(this, "¿Marcar al usuario como " + nuevo + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            mostrarResultado(dUsuario.cambiarEstado(id, nuevo));
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void cambiarClave() {
        if (txtId.getText().isEmpty()) {
            aviso("Seleccione un usuario de la tabla.");
            return;
        }
        String clave = new String(txtClave.getPassword());
        if (clave.isEmpty()) {
            aviso("Escriba la contraseña nueva en el campo Contraseña.");
            txtClave.requestFocus();
            return;
        }
        try {
            mostrarResultado(dUsuario.cambiarClave(Integer.parseInt(txtId.getText()), clave));
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void mostrarResultado(String mensaje) {
        boolean ok = mensaje != null && mensaje.contains("correctamente");
        JOptionPane.showMessageDialog(this, mensaje, ok ? "Listo" : "Aviso",
                ok ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
        if (ok) {
            cargarUsuarios();
            limpiar();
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnClave;
    private javax.swing.JButton btnEstado;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboRol;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tblUsuarios;
    private javax.swing.JPasswordField txtClave;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
