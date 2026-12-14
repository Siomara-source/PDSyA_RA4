package Presentacion;

import Datos.DInventario;
import Util.Sesion;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class FrmInventario extends javax.swing.JFrame {

    
    private final DInventario dInventario = new DInventario();
    private DefaultTableModel modeloStock;
    private DefaultTableModel modeloMov;

    public FrmInventario() {
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        if (!Sesion.getInstance().tienePermiso("CONSULTAR_INVENTARIO")) {
            JOptionPane.showMessageDialog(this, "Su rol no tiene permiso para consultar el inventario.");
            SwingUtilities.invokeLater(this::dispose);
            return;
        }

        modeloStock = new DefaultTableModel(
                new Object[]{"ID", "Producto", "Tipo", "Litros", "Precio", "Stock", "Mínimo", "Situación"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tblStock.setModel(modeloStock);
        tblStock.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        modeloMov = new DefaultTableModel(
                new Object[]{"Fecha", "Producto", "Movimiento", "Signo", "Cantidad", "N° Pedido", "N° Compra", "Observación"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tblMovimientos.setModel(modeloMov);

        cargarTodo();

        chkStockBajo.addActionListener(e -> cargarStock());
        tblStock.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarMovimientos();
            }
        });
        btnActualizar.addActionListener(e -> cargarTodo());
        btnCerrar.addActionListener(e -> dispose());
    }


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblAlerta = new javax.swing.JLabel();
        chkStockBajo = new javax.swing.JCheckBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblStock = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblMovimientos = new javax.swing.JTable();
        btnActualizar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        chkStockBajo.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        chkStockBajo.setText("Solo stock bajo");

        tblStock.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblStock);

        tblMovimientos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblMovimientos);

        btnActualizar.setBackground(new java.awt.Color(153, 204, 255));
        btnActualizar.setText("Actualizar");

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
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(chkStockBajo)
                            .addComponent(lblAlerta, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(86, 86, 86)
                        .addComponent(btnActualizar)
                        .addGap(48, 48, 48)
                        .addComponent(btnCerrar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblAlerta)
                .addGap(26, 26, 26)
                .addComponent(chkStockBajo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizar)
                    .addComponent(btnCerrar))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmInventario().setVisible(true);
            }
        });
    }

    private void cargarTodo() {
        cargarStock();
        cargarMovimientos();
    }

    private void cargarStock() {
        try {
            List<Object[]> filas = dInventario.listarStock();
            modeloStock.setRowCount(0);
            for (Object[] f : filas) {
                if (chkStockBajo.isSelected() && !"BAJO".equals(f[7])) {
                    continue; // "solo stock bajo" activado
                }
                modeloStock.addRow(f);
            }

            int bajos = dInventario.contarStockBajo();
            lblAlerta.setForeground(bajos == 0 ? new java.awt.Color(0, 120, 0) : new java.awt.Color(190, 30, 30));
            lblAlerta.setText(bajos == 0
                    ? "Todo el stock está por encima del mínimo."
                    : "ATENCIÓN: " + bajos + " producto(s) con stock bajo.");
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void cargarMovimientos() {
        try {
            int fila = tblStock.getSelectedRow();
            int idProducto = fila < 0 ? 0 : ((Number) modeloStock.getValueAt(fila, 0)).intValue();

            modeloMov.setRowCount(0);
            for (Object[] f : dInventario.listarMovimientos(idProducto)) {
                modeloMov.addRow(f);
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void errorBD(SQLException ex) {
        String estado = ex.getSQLState();
        String msg = (estado != null && !"45000".equals(estado))
                ? "No se pudo conectar con la base de datos. Revise que MySQL esté encendido en XAMPP."
                : ex.getMessage();
        JOptionPane.showMessageDialog(this, msg, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JCheckBox chkStockBajo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblAlerta;
    private javax.swing.JTable tblMovimientos;
    private javax.swing.JTable tblStock;
    // End of variables declaration//GEN-END:variables
}
