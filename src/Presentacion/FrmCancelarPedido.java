package Presentacion;

import Datos.DCancelacion;
import Util.Sesion;
import java.sql.SQLException;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;


public class FrmCancelarPedido extends javax.swing.JFrame {

   private final DCancelacion dCancelacion = new DCancelacion();
    private DefaultTableModel modelo;

    public FrmCancelarPedido() {
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        if (!Sesion.getInstance().tienePermiso("CANCELAR_PEDIDO")) {
            JOptionPane.showMessageDialog(this, "Su rol no tiene permiso para cancelar pedidos.");
            SwingUtilities.invokeLater(this::dispose);
            return;
        }

        modelo = new DefaultTableModel(
                new Object[]{"N° Pedido", "Cliente", "Zona", "Total", "Pagado", "Delivery", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tblPedidos.setModel(modelo);
        tblPedidos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        cargarPedidos();

        btnCancelar.addActionListener(e -> cancelar());
        btnActualizar.addActionListener(e -> cargarPedidos());
        btnCerrar.addActionListener(e -> dispose());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblPedidos = new javax.swing.JTable();
        txtMotivo = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        chkRetenerDelivery = new javax.swing.JCheckBox();
        btnCancelar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblPedidos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblPedidos);

        jLabel1.setText("MOTIVO:");

        chkRetenerDelivery.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        chkRetenerDelivery.setText("Retener costo de delivery");

        btnCancelar.setBackground(new java.awt.Color(153, 204, 255));
        btnCancelar.setText("Cancelar pedido");

        btnActualizar.setBackground(new java.awt.Color(153, 204, 255));
        btnActualizar.setText("Actualizar");

        btnCerrar.setBackground(new java.awt.Color(204, 0, 0));
        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrar.setText("Cerrar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(txtMotivo))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(chkRetenerDelivery))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(btnCancelar)
                .addGap(18, 18, 18)
                .addComponent(btnActualizar)
                .addGap(33, 33, 33)
                .addComponent(btnCerrar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMotivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(chkRetenerDelivery)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar)
                    .addComponent(btnActualizar)
                    .addComponent(btnCerrar))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmCancelarPedido().setVisible(true);
            }
        });
    }

    private void cargarPedidos() {
        try {
            modelo.setRowCount(0);
            for (Object[] f : dCancelacion.listarPedidosCancelables()) {
                modelo.addRow(f);
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void cancelar() {
        int fila = tblPedidos.getSelectedRow();
        if (fila < 0) {
            aviso("Seleccione un pedido de la tabla.");
            return;
        }
        String motivo = txtMotivo.getText().trim();
        if (motivo.isEmpty()) {
            aviso("Escriba el motivo de la cancelación.");
            txtMotivo.requestFocus();
            return;
        }
        if (motivo.length() > 200) {
            aviso("El motivo no puede pasar de 200 caracteres.");
            return;
        }

        int idPedido = ((Number) modelo.getValueAt(fila, 0)).intValue();
        double pagado = ((Number) modelo.getValueAt(fila, 4)).doubleValue();
        double delivery = ((Number) modelo.getValueAt(fila, 5)).doubleValue();
        boolean retener = chkRetenerDelivery.isSelected();
        double reembolso = Math.max(pagado - (retener ? delivery : 0), 0);

        int r = JOptionPane.showConfirmDialog(this,
                String.format(Locale.US,
                        "¿Cancelar el pedido N° %d?%nSe devolverá el stock y se reembolsará S/ %.2f.",
                        idPedido, reembolso),
                "Confirmar cancelación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            dCancelacion.cancelar(idPedido, motivo, retener);
            JOptionPane.showMessageDialog(this,
                    "Pedido N° " + idPedido + " cancelado correctamente.",
                    "Listo", JOptionPane.INFORMATION_MESSAGE);
            txtMotivo.setText("");
            chkRetenerDelivery.setSelected(false);
            cargarPedidos();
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
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JCheckBox chkRetenerDelivery;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPedidos;
    private javax.swing.JTextField txtMotivo;
    // End of variables declaration//GEN-END:variables
}
