package Presentacion;

import Datos.DContacto;
import Util.Sesion;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class FrmTelefonos extends javax.swing.JFrame {

    private final DContacto dContacto = new DContacto();
    private final int idCliente;
    private DefaultTableModel modelo;

    public FrmTelefonos(int idCliente, String nombreCliente) {
        this.idCliente = idCliente;
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        if (!Sesion.getInstance().tienePermiso("GESTIONAR_CLIENTES")) {
            JOptionPane.showMessageDialog(this, "Su rol no tiene permiso para gestionar clientes.");
            SwingUtilities.invokeLater(this::dispose);
            return;
        }

        setTitle("Teléfonos del cliente");
        lblCliente.setText("Teléfonos de: " + nombreCliente);
        txtEtiqueta.setText("Personal");

        modelo = new DefaultTableModel(new Object[]{"ID", "Número", "Etiqueta", "Principal"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tblTelefonos.setModel(modelo);

        cargar();

        btnAgregar.addActionListener(e -> agregar());
        btnCerrar.addActionListener(e -> dispose());
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCliente = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTelefonos = new javax.swing.JTable();
        txtNumero = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtEtiqueta = new javax.swing.JTextField();
        chkPrincipal = new javax.swing.JCheckBox();
        btnAgregar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblTelefonos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblTelefonos);

        jLabel1.setText("NÚMERO:");

        jLabel2.setText("ETIQUETA:");

        chkPrincipal.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        chkPrincipal.setText("Es el principal");

        btnAgregar.setBackground(new java.awt.Color(153, 204, 255));
        btnAgregar.setText("Agregar");

        btnCerrar.setBackground(new java.awt.Color(204, 0, 0));
        btnCerrar.setText("Cerrar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(lblCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(txtEtiqueta))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtNumero, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(chkPrincipal))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(btnAgregar)
                        .addGap(31, 31, 31)
                        .addComponent(btnCerrar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCliente)
                .addGap(29, 29, 29)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNumero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEtiqueta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(chkPrincipal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar)
                    .addComponent(btnCerrar))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void cargar() {
        try {
            modelo.setRowCount(0);
            for (Object[] f : dContacto.listarTelefonos(idCliente)) {
                modelo.addRow(f);
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void agregar() {
        String numero = txtNumero.getText().trim();
        if (numero.isEmpty()) {
            aviso("Ingrese el número de teléfono.");
            txtNumero.requestFocus();
            return;
        }
        try {
            String msg = dContacto.registrarTelefono(idCliente, numero, txtEtiqueta.getText().trim(),
                    chkPrincipal.isSelected());
            boolean ok = msg != null && msg.contains("correctamente");
            JOptionPane.showMessageDialog(this, msg, ok ? "Listo" : "Aviso",
                    ok ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
            if (ok) {
                txtNumero.setText("");
                txtEtiqueta.setText("Personal");
                chkPrincipal.setSelected(false);
                cargar();
            }
        } catch (SQLException ex) {
            errorBD(ex);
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
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JCheckBox chkPrincipal;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JTable tblTelefonos;
    private javax.swing.JTextField txtEtiqueta;
    private javax.swing.JTextField txtNumero;
    // End of variables declaration//GEN-END:variables
}
