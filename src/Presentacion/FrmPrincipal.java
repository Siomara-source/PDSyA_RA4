package Presentacion;

import Entidades.EUsuario;
import Util.Sesion;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class FrmPrincipal extends javax.swing.JFrame {

    
        public FrmPrincipal() {
        initComponents();
        setLocationRelativeTo(null);

        EUsuario u = Sesion.getInstance().getUsuario();
        if (u == null) { 
            JOptionPane.showMessageDialog(this, "Primero debe iniciar sesión.");
            new FrmLogin().setVisible(true);
            dispose();
            return;
        }

        lblBienvenido.setText("Bienvenido(a), " + u.getNombreCompleto());
        lblRol.setText("Rol: " + u.getNombreRol());

        configurar(btnClientes,   "GESTIONAR_CLIENTES",           "Clientes");
        configurar(btnPedido,     "REGISTRAR_PEDIDO",             "Nuevo pedido");
        configurar(btnPago,       "REGISTRAR_PAGO",               "Registrar pago");
        configurar(btnCancelar,   "CANCELAR_PEDIDO",              "Cancelar pedido");
        configurar(btnProgramar,  "PROGRAMAR_ENTREGA",            "Programar entrega");
        configurar(btnResultado,  "REGISTRAR_RESULTADO_ENTREGA",  "Resultado de entrega");
        configurar(btnInventario, "CONSULTAR_INVENTARIO",         "Inventario");
        configurar(btnCompra,     "REGISTRAR_COMPRA",             "Compras");
        configurar(btnReportes,   "CONSULTAR_REPORTES",           "Reportes");
        configurar(btnUsuarios,   "GESTIONAR_USUARIOS",           "Usuarios");

        btnCerrarSesion.addActionListener(e -> cerrarSesion());
    }

    private void configurar(JButton boton, String permiso, String modulo) {
        boolean permitido = Sesion.getInstance().tienePermiso(permiso);
        boton.setEnabled(permitido);
        if (!permitido) {
            boton.setToolTipText("Tu rol no tiene permiso para esta opción");
        }
        boton.addActionListener(e -> abrirModulo(modulo));
    }

    private void abrirModulo(String modulo) {
        switch (modulo) {
            case "Clientes": new FrmClientes().setVisible(true); break;
            case "Nuevo pedido": new FrmPedido().setVisible(true); break;
            case "Registrar pago": new FrmPago().setVisible(true); break;
            case "Programar entrega": new FrmProgramarEntrega().setVisible(true); break;
            case "Resultado de entrega": new FrmResultadoEntrega().setVisible(true); break;
            case "Inventario": new FrmInventario().setVisible(true); break;
            case "Compras": new FrmCompra().setVisible(true); break;
            case "Usuarios": new FrmUsuarios().setVisible(true); break;
            case "Reportes": new FrmReportes().setVisible(true); break;
            case "Cancelar pedido": new FrmCancelarPedido().setVisible(true); break;
            default:
                JOptionPane.showMessageDialog(this,
                        "El módulo \"" + modulo + "\" se construirá en los siguientes pasos.");
        }
    }

    private void cerrarSesion() {
        Sesion.getInstance().cerrar();
        new FrmLogin().setVisible(true);
        dispose();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPasswordField1 = new javax.swing.JPasswordField();
        lblBienvenido = new javax.swing.JLabel();
        lblRol = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        btnClientes = new javax.swing.JButton();
        btnPedido = new javax.swing.JButton();
        btnPago = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnProgramar = new javax.swing.JButton();
        btnResultado = new javax.swing.JButton();
        btnInventario = new javax.swing.JButton();
        btnCompra = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();

        jPasswordField1.setText("jPasswordField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblBienvenido.setFont(new java.awt.Font("Sunday Best", 3, 24)); // NOI18N
        lblBienvenido.setText("Bienvenido");

        lblRol.setText("Rol:");

        jPanel1.setLayout(new java.awt.GridLayout(5, 2, 10, 10));

        btnClientes.setText("Clientes");
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });

        btnPedido.setText("Nuevo Pedido");

        btnPago.setText("Registrar Pago");

        btnCancelar.setText("Cancelar pedido");

        btnProgramar.setText("Programar Entrega");

        btnResultado.setText("Resultado de entrega");

        btnInventario.setText("Inventario");

        btnCompra.setText("Compras");

        btnReportes.setText("Reportes");

        btnUsuarios.setText("Usuarios");

        btnCerrarSesion.setBackground(new java.awt.Color(204, 0, 0));
        btnCerrarSesion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrarSesion.setText("Cerrar sesión");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnPedido)
                            .addComponent(btnClientes))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnCompra)
                            .addComponent(btnInventario))
                        .addGap(100, 100, 100))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnPago)
                                .addGap(72, 72, 72)
                                .addComponent(btnResultado))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(btnProgramar)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnUsuarios))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(btnCancelar)
                                    .addGap(94, 94, 94)
                                    .addComponent(btnReportes))))
                        .addGap(0, 71, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(lblRol))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(159, 159, 159)
                        .addComponent(btnCerrarSesion)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblBienvenido)
                .addGap(128, 128, 128))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblBienvenido)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblRol)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnClientes)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnPedido)
                                    .addComponent(btnInventario)))))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCompra)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnPago)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnCancelar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnResultado)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnReportes)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnProgramar)
                        .addGap(18, 18, 18)
                        .addComponent(btnCerrarSesion))
                    .addComponent(btnUsuarios))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
    }//GEN-LAST:event_btnClientesActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmPrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnCompra;
    private javax.swing.JButton btnInventario;
    private javax.swing.JButton btnPago;
    private javax.swing.JButton btnPedido;
    private javax.swing.JButton btnProgramar;
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btnResultado;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblRol;
    // End of variables declaration//GEN-END:variables
}
