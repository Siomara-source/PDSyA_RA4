package Presentacion;

import Datos.DCompra;
import Datos.DProducto;
import Entidades.EProducto;
import Util.ItemCombo;
import Util.Sesion;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class FrmCompra extends javax.swing.JFrame {

    private final DCompra dCompra = new DCompra();
    private final DProducto dProducto = new DProducto();
    private DefaultTableModel modeloDetalle;
    private DefaultTableModel modeloCompras;
    private List<ItemCombo> proveedores = new ArrayList<>();
    private List<EProducto> productos = new ArrayList<>();
    private final List<LineaCompra> lineas = new ArrayList<>();

    private static class LineaCompra {
        final int idProducto;
        final String nombre;
        final int cantidad;
        final double precio;

        LineaCompra(int idProducto, String nombre, int cantidad, double precio) {
            this.idProducto = idProducto;
            this.nombre = nombre;
            this.cantidad = cantidad;
            this.precio = precio;
        }

        double subtotal() {
            return Math.round(cantidad * precio * 100.0) / 100.0;
        }
    }

    public FrmCompra() {
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        if (!Sesion.getInstance().tienePermiso("REGISTRAR_COMPRA")) {
            JOptionPane.showMessageDialog(this, "Su rol no tiene permiso para registrar compras.");
            SwingUtilities.invokeLater(this::dispose);
            return;
        }

        spnCantidad.setModel(new SpinnerNumberModel(1, 1, 5000, 1));
        txtDetalle.setEditable(false);
        txtDetalle.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 12));
        txtDetalle.setText("Seleccione una compra del historial para ver su detalle.");

        modeloDetalle = new DefaultTableModel(new Object[]{"Producto", "Cantidad", "Precio", "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tblDetalle.setModel(modeloDetalle);
        tblDetalle.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        modeloCompras = new DefaultTableModel(
                new Object[]{"N° Compra", "Fecha", "Proveedor", "Registrado por", "Total"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tblCompras.setModel(modeloCompras);
        tblCompras.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        cargarCombos();
        cargarCompras();
        refrescarDetalle();

        btnAgregar.addActionListener(e -> agregar());
        btnQuitar.addActionListener(e -> quitar());
        btnRegistrar.addActionListener(e -> registrar());
        btnNuevo.addActionListener(e -> limpiar());
        btnCerrar.addActionListener(e -> dispose());
        tblCompras.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                mostrarDetalleCompra();
            }
        });
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollBar1 = new javax.swing.JScrollBar();
        cboProveedor = new javax.swing.JComboBox<>();
        cboProducto = new javax.swing.JComboBox<>();
        spnCantidad = new javax.swing.JSpinner();
        txtPrecio = new javax.swing.JTextField();
        btnAgregar = new javax.swing.JButton();
        btnQuitar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDetalle = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCompras = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtDetalle = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnAgregar.setBackground(new java.awt.Color(153, 204, 255));
        btnAgregar.setText("Agregar");

        btnQuitar.setBackground(new java.awt.Color(204, 0, 0));
        btnQuitar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnQuitar.setText("Quitar");

        tblDetalle.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblDetalle);

        btnRegistrar.setBackground(new java.awt.Color(153, 204, 255));
        btnRegistrar.setText("Registrar Compra");

        btnNuevo.setBackground(new java.awt.Color(153, 255, 102));
        btnNuevo.setText("Nuevo");

        btnCerrar.setBackground(new java.awt.Color(204, 0, 0));
        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrar.setText("Cerrar");

        tblCompras.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblCompras);

        txtDetalle.setColumns(20);
        txtDetalle.setRows(5);
        jScrollPane3.setViewportView(txtDetalle);

        jLabel1.setText("Proovedor:");

        jLabel2.setText("Producto:");

        jLabel3.setText("Precio:");

        jLabel4.setText("Cantidad:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(btnAgregar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnQuitar)
                        .addGap(88, 88, 88))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel1)
                                    .addGap(18, 18, 18)
                                    .addComponent(cboProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel2)
                                    .addGap(24, 24, 24)
                                    .addComponent(cboProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addGap(47, 47, 47)
                                    .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jLabel4)))
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(spnCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 328, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnRegistrar)
                                .addGap(18, 18, 18)
                                .addComponent(btnNuevo)
                                .addGap(22, 22, 22)
                                .addComponent(btnCerrar))
                            .addComponent(lblTotal))))
                .addGap(0, 9, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar)
                    .addComponent(btnQuitar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTotal)
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnNuevo)
                    .addComponent(btnCerrar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmCompra().setVisible(true);
            }
        });
    }

    private void cargarCombos() {
        try {
            proveedores = dCompra.listarProveedoresActivos();
            cboProveedor.removeAllItems();
            for (ItemCombo p : proveedores) {
                cboProveedor.addItem(p.getTexto());
            }

            productos = new ArrayList<>();
            for (EProducto p : dProducto.listarProductos()) {
                if ("ACTIVO".equals(p.getEstado())) {
                    productos.add(p);
                }
            }
            cboProducto.removeAllItems();
            for (EProducto p : productos) {
                cboProducto.addItem(p.getNombreProducto() + " (stock " + p.getStock() + ")");
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void cargarCompras() {
        try {
            modeloCompras.setRowCount(0);
            for (Object[] f : dCompra.listarCompras()) {
                modeloCompras.addRow(f);
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void agregar() {
        int idx = cboProducto.getSelectedIndex();
        if (idx < 0) {
            aviso("Seleccione un producto.");
            return;
        }
        double precio;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            aviso("Ingrese un precio de compra válido (ejemplo: 4.50).");
            txtPrecio.requestFocus();
            return;
        }
        precio = Math.round(precio * 100.0) / 100.0;
        if (precio <= 0) {
            aviso("El precio debe ser mayor a cero.");
            txtPrecio.requestFocus();
            return;
        }

        EProducto p = productos.get(idx);
        for (LineaCompra l : lineas) {
            if (l.idProducto == p.getIdProducto()) {
                aviso("Ese producto ya está en la lista. Quítelo si quiere cambiar la cantidad o el precio.");
                return;
            }
        }
        int cantidad = ((Number) spnCantidad.getValue()).intValue();
        lineas.add(new LineaCompra(p.getIdProducto(), p.getNombreProducto(), cantidad, precio));
        txtPrecio.setText("");
        spnCantidad.setValue(1);
        refrescarDetalle();
    }

    private void quitar() {
        int fila = tblDetalle.getSelectedRow();
        if (fila < 0) {
            aviso("Seleccione una línea de la tabla para quitarla.");
            return;
        }
        lineas.remove(fila);
        refrescarDetalle();
    }

    private void refrescarDetalle() {
        modeloDetalle.setRowCount(0);
        double total = 0;
        for (LineaCompra l : lineas) {
            modeloDetalle.addRow(new Object[]{l.nombre, l.cantidad, l.precio, l.subtotal()});
            total += l.subtotal();
        }
        lblTotal.setText(String.format(Locale.US, "Total de la compra: S/ %.2f", total));
    }

    private void registrar() {
        int idxProv = cboProveedor.getSelectedIndex();
        if (idxProv < 0) {
            aviso("Seleccione el proveedor.");
            return;
        }
        if (lineas.isEmpty()) {
            aviso("Agregue al menos un producto a la compra.");
            return;
        }
        int r = JOptionPane.showConfirmDialog(this, "¿Registrar la compra? El stock aumentará.",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < lineas.size(); i++) {
            LineaCompra l = lineas.get(i);
            if (i > 0) {
                json.append(",");
            }
            json.append(String.format(Locale.US, "{\"IdProducto\":%d,\"Cantidad\":%d,\"PrecioUnitario\":%.2f}",
                    l.idProducto, l.cantidad, l.precio));
        }
        json.append("]");

        try {
            int idCompra = dCompra.registrar(proveedores.get(idxProv).getId(),
                    Sesion.getInstance().getUsuario().getIdUsuario(), json.toString());
            JOptionPane.showMessageDialog(this,
                    "Compra N° " + idCompra + " registrada correctamente.\nEl stock fue actualizado.",
                    "Listo", JOptionPane.INFORMATION_MESSAGE);
            limpiar();
            cargarCombos();   
            cargarCompras();
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void limpiar() {
        lineas.clear();
        txtPrecio.setText("");
        spnCantidad.setValue(1);
        refrescarDetalle();
    }

    private void mostrarDetalleCompra() {
        int fila = tblCompras.getSelectedRow();
        if (fila < 0) {
            return;
        }
        int idCompra = ((Number) modeloCompras.getValueAt(fila, 0)).intValue();
        try {
            StringBuilder sb = new StringBuilder("Compra N° " + idCompra + "\n");
            for (Object[] f : dCompra.detalleCompra(idCompra)) {
                sb.append(String.format(Locale.US, "  %-28s %4d x S/ %7.2f = S/ %8.2f%n",
                        f[0], f[1], f[2], f[3]));
            }
            txtDetalle.setText(sb.toString());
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
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnQuitar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboProducto;
    private javax.swing.JComboBox<String> cboProveedor;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollBar jScrollBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JSpinner spnCantidad;
    private javax.swing.JTable tblCompras;
    private javax.swing.JTable tblDetalle;
    private javax.swing.JTextArea txtDetalle;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
