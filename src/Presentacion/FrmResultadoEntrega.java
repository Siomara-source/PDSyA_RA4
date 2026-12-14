package Presentacion;

import Datos.DEntrega;
import Datos.DPago;
import Entidades.EPedidoInfo;
import Util.Sesion;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;



public class FrmResultadoEntrega extends javax.swing.JFrame {

    private final DEntrega dEntrega = new DEntrega();
    private final DPago dPago = new DPago();
    private DefaultTableModel modelo;
    private List<Object[]> filas = new ArrayList<>();

    public FrmResultadoEntrega() {
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        if (!Sesion.getInstance().tienePermiso("REGISTRAR_RESULTADO_ENTREGA")) {
            JOptionPane.showMessageDialog(this, "Su rol no tiene permiso para registrar resultados de entrega.");
            SwingUtilities.invokeLater(this::dispose);
            return;
        }

        txtInfo.setEditable(false);
        txtInfo.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 12));
        txtInfo.setText("Seleccione una entrega de la tabla.");

        modelo = new DefaultTableModel(
                new Object[]{"N° Entrega", "N° Pedido", "Intento", "Hora acordada", "Cliente", "Zona", "Dirección"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tblEntregas.setModel(modelo);
        tblEntregas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        cargarEntregas();

        tblEntregas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                mostrarDetalle();
            }
        });
        btnExitosa.addActionListener(e -> registrar(true));
        btnFallida.addActionListener(e -> registrar(false));
        btnActualizar.addActionListener(e -> cargarEntregas());
        btnCerrar.addActionListener(e -> dispose());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblEntregas = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtInfo = new javax.swing.JTextArea();
        txtObservacion = new javax.swing.JTextField();
        chkClienteCancela = new javax.swing.JCheckBox();
        btnExitosa = new javax.swing.JButton();
        btnFallida = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblEntregas.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblEntregas);

        txtInfo.setColumns(20);
        txtInfo.setRows(5);
        jScrollPane2.setViewportView(txtInfo);

        txtObservacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtObservacionActionPerformed(evt);
            }
        });

        chkClienteCancela.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        chkClienteCancela.setText("El cliente cancela");

        btnExitosa.setBackground(new java.awt.Color(153, 204, 255));
        btnExitosa.setText("Entrega Exitosa");

        btnFallida.setBackground(new java.awt.Color(153, 204, 255));
        btnFallida.setText("Entrega Fallida");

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
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)
                                .addComponent(txtObservacion))
                            .addComponent(chkClienteCancela))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnExitosa)
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnCerrar)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnFallida)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                                .addComponent(btnActualizar)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtObservacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkClienteCancela)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExitosa)
                    .addComponent(btnFallida)
                    .addComponent(btnActualizar))
                .addGap(18, 18, 18)
                .addComponent(btnCerrar)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtObservacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtObservacionActionPerformed
    }//GEN-LAST:event_txtObservacionActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmResultadoEntrega().setVisible(true);
            }
        });
    }
    
    private void cargarEntregas() {
        try {
            int idUsuario = Sesion.getInstance().getUsuario().getIdUsuario();
            filas = dEntrega.listarEntregasProgramadas(idUsuario); // el SP filtra por repartidor
            modelo.setRowCount(0);
            for (Object[] f : filas) {
                modelo.addRow(new Object[]{f[0], f[1], f[2], f[3], f[6], f[11], f[8]});
            }
            txtInfo.setText(filas.isEmpty() ? "No hay entregas programadas." : "Seleccione una entrega de la tabla.");
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void mostrarDetalle() {
        int fila = tblEntregas.getSelectedRow();
        if (fila < 0) {
            return;
        }
        Object[] f = filas.get(fila);
        try {
            EPedidoInfo info = dPago.consultarPedido(((Number) f[1]).intValue());
            String saldo = "";
            if (info != null) {
                saldo = String.format(Locale.US, "%nSaldo por cobrar: S/ %.2f", info.getSaldo());
                if (info.getSaldo() > 0.001) {
                    saldo += "\n(Debe cobrarlo en \"Registrar pago\" antes de confirmar la entrega)";
                }
            }
            txtInfo.setText("Cliente:   " + f[6]
                    + "\nTeléfono:  " + (f[7] == null ? "-" : f[7])
                    + "\nDirección: " + f[8]
                    + "\nReferencia: " + (f[9] == null ? "-" : f[9])
                    + "\nRecibe:    " + (f[10] == null ? "-" : f[10])
                    + "\nRepartidor: " + f[4] + "   Vehículo: " + f[5]
                    + saldo);
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void registrar(boolean exitosa) {
        int fila = tblEntregas.getSelectedRow();
        if (fila < 0) {
            aviso("Seleccione una entrega de la tabla.");
            return;
        }
        String obs = txtObservacion.getText().trim();
        if (!exitosa && obs.isEmpty()) {
            aviso("Indique el motivo de la falla en Observación.");
            txtObservacion.requestFocus();
            return;
        }
        if (obs.length() > 200) {
            aviso("La observación no puede pasar de 200 caracteres.");
            return;
        }

        int r = JOptionPane.showConfirmDialog(this,
                exitosa ? "¿Confirmar que la entrega fue EXITOSA?" : "¿Registrar la entrega como FALLIDA?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }

        int idEntrega = ((Number) filas.get(fila)[0]).intValue();
        int idPedido = ((Number) filas.get(fila)[1]).intValue();
        try {
            dEntrega.registrarResultado(idEntrega, exitosa, obs.isEmpty() ? null : obs,
                    chkClienteCancela.isSelected());

            EPedidoInfo info = dPago.consultarPedido(idPedido);
            String estado = info == null ? "?" : info.getEstado();
            String msg;
            if (exitosa) {
                msg = "Entrega confirmada. El pedido N° " + idPedido + " quedó " + estado + ".";
            } else if ("CANCELADO".equals(estado)) {
                msg = "Entrega fallida registrada.\nEl pedido N° " + idPedido
                        + " fue CANCELADO (segundo intento fallido o el cliente canceló).";
            } else {
                msg = "Entrega fallida registrada.\nEl pedido N° " + idPedido + " quedó en " + estado
                        + " y debe reprogramarse.";
            }
            JOptionPane.showMessageDialog(this, msg, "Listo", JOptionPane.INFORMATION_MESSAGE);

            txtObservacion.setText("");
            chkClienteCancela.setSelected(false);
            cargarEntregas();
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
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnExitosa;
    private javax.swing.JButton btnFallida;
    private javax.swing.JCheckBox chkClienteCancela;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblEntregas;
    private javax.swing.JTextArea txtInfo;
    private javax.swing.JTextField txtObservacion;
    // End of variables declaration//GEN-END:variables
}
