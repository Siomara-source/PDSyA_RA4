package Presentacion;

import Datos.DEntrega;
import Util.ItemCombo;
import Util.Sesion;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerDateModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;


public class FrmProgramarEntrega extends javax.swing.JFrame {

    
    private final DEntrega dEntrega = new DEntrega();
    private DefaultTableModel modelo;
    private List<ItemCombo> repartidores = new ArrayList<>();
    private List<ItemCombo> vehiculos = new ArrayList<>();

    public FrmProgramarEntrega() {
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        if (!Sesion.getInstance().tienePermiso("PROGRAMAR_ENTREGA")) {
            JOptionPane.showMessageDialog(this, "Su rol no tiene permiso para programar entregas.");
            SwingUtilities.invokeLater(this::dispose);
            return;
        }

        modelo = new DefaultTableModel(
                new Object[]{"N° Pedido", "Cliente", "Zona", "Dirección", "Total", "Pagado", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tblPedidos.setModel(modelo);
        tblPedidos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.HOUR_OF_DAY, 2);
        spnFecha.setModel(new SpinnerDateModel(cal.getTime(), null, null, Calendar.MINUTE));
        spnFecha.setEditor(new JSpinner.DateEditor(spnFecha, "dd/MM/yyyy HH:mm"));

        cargarCombos();
        cargarPedidos();

        btnProgramar.addActionListener(e -> programar());
        btnActualizar.addActionListener(e -> {
            cargarCombos();
            cargarPedidos();
        });
        btnCerrar.addActionListener(e -> dispose());
    }



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblPedidos = new javax.swing.JTable();
        cboRepartidor = new javax.swing.JComboBox<>();
        cboVehiculo = new javax.swing.JComboBox<>();
        spnFecha = new javax.swing.JSpinner();
        btnProgramar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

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

        btnProgramar.setBackground(new java.awt.Color(153, 204, 255));
        btnProgramar.setText("Programar");

        btnActualizar.setBackground(new java.awt.Color(153, 204, 255));
        btnActualizar.setText("Actualizar");

        btnCerrar.setBackground(new java.awt.Color(204, 0, 0));
        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrar.setText("Cerrar");

        jLabel1.setText("Repartidor:");

        jLabel2.setText("Vehículo:");

        jLabel3.setText("Fecha:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnProgramar)
                                .addGap(32, 32, 32)
                                .addComponent(btnActualizar)
                                .addGap(18, 18, 18)
                                .addComponent(btnCerrar))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(spnFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(cboRepartidor, 0, 220, Short.MAX_VALUE)
                                        .addComponent(cboVehiculo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboRepartidor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(spnFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnProgramar)
                    .addComponent(btnActualizar)
                    .addComponent(btnCerrar))
                .addContainerGap(76, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmProgramarEntrega().setVisible(true);
            }
        });
    }
    
    private void cargarCombos() {
        try {
            repartidores = dEntrega.listarRepartidores();
            cboRepartidor.removeAllItems();
            for (ItemCombo r : repartidores) {
                cboRepartidor.addItem(r.getTexto());
            }
            vehiculos = dEntrega.listarVehiculos();
            cboVehiculo.removeAllItems();
            for (ItemCombo v : vehiculos) {
                cboVehiculo.addItem(v.getTexto());
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void cargarPedidos() {
        try {
            modelo.setRowCount(0);
            for (Object[] fila : dEntrega.listarPedidosPorProgramar()) {
                modelo.addRow(fila);
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void programar() {
        int fila = tblPedidos.getSelectedRow();
        if (fila < 0) {
            aviso("Seleccione un pedido de la tabla.");
            return;
        }
        if (cboRepartidor.getSelectedIndex() < 0) {
            aviso("Seleccione el repartidor.");
            return;
        }
        if (cboVehiculo.getSelectedIndex() < 0) {
            aviso("No hay vehículos disponibles.");
            return;
        }
        java.util.Date fecha = (java.util.Date) spnFecha.getValue();
        if (!fecha.after(new java.util.Date())) {
            aviso("La hora acordada debe ser futura.");
            return;
        }

        int idPedido = ((Number) modelo.getValueAt(fila, 0)).intValue();
        try {
            dEntrega.programar(idPedido,
                    repartidores.get(cboRepartidor.getSelectedIndex()).getId(),
                    vehiculos.get(cboVehiculo.getSelectedIndex()).getId(),
                    new Timestamp(fecha.getTime()));
            JOptionPane.showMessageDialog(this,
                    "Entrega del pedido N° " + idPedido + " programada correctamente.",
                    "Listo", JOptionPane.INFORMATION_MESSAGE);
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
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnProgramar;
    private javax.swing.JComboBox<String> cboRepartidor;
    private javax.swing.JComboBox<String> cboVehiculo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner spnFecha;
    private javax.swing.JTable tblPedidos;
    // End of variables declaration//GEN-END:variables
}
