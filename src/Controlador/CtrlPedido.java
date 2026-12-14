package Controlador;

import Entidades.ECliente;
import Entidades.EDetallePedido;
import Entidades.EDireccion;
import Entidades.EProducto;
import Negocio.NPedido;
import Negocio.NegocioException;
import Remoto.PedidoRemoto;
import Util.Sesion;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import patronesdecorator.Cobro;


public class CtrlPedido extends CtrlBase<CtrlPedido.IVistaPedido> {

    public interface IVistaPedido extends IVistaBase {

        void mostrarProductos(List<EProducto> productos);

        void mostrarCliente(String texto);

        void mostrarDirecciones(List<EDireccion> direcciones);

        void mostrarDetalle(List<EDetallePedido> detalle);

        void setEnvases(int envases);

        void mostrarResumen(String texto);

        void reiniciarFormulario();

        void enfocarDocumento();

        int getDireccionSeleccionada();

        int getEnvases();
    }

    private final NPedido nPedido = new NPedido();          // borrador local (Builder + Decorator)
    private final PedidoRemoto servicio = new PedidoRemoto(); // microservicio de Pedidos

    private List<EProducto> productos = new ArrayList<>();
    private List<EDireccion> direcciones = new ArrayList<>();
    private ECliente clienteActual = null;

    public CtrlPedido(IVistaPedido vista) {
        super(vista);
    }

    public boolean autorizado() {
        return autorizado("REGISTRAR_PEDIDO", "Su rol no tiene permiso para registrar pedidos.");
    }

    public void iniciar() {
        try {
            nPedido.setGarantiaPorEnvase(servicio.obtenerGarantiaEnvase());
            cargarProductos();
        } catch (NegocioException ex) {
            reglaIncumplida(ex);
        }
        actualizarResumen();
    }

    private void cargarProductos() throws NegocioException {
        productos = servicio.listarProductosActivos();
        vista.mostrarProductos(productos);
    }

    public void buscarCliente(String tipoDoc, String documento) {
        try {
            ECliente c = servicio.buscarClienteParaPedido(tipoDoc, documento);
            clienteActual = c;
            vista.mostrarCliente(c.getNombre() + " (" + c.getTipoCliente() + ")");
            direcciones = servicio.listarDirecciones(c.getIdcliente());
            vista.mostrarDirecciones(direcciones);
            if (direcciones.isEmpty()) {
                vista.aviso("Este cliente no tiene direcciones registradas.");
            }
            actualizarResumen();
        } catch (NegocioException ex) {
            limpiarCliente();
            vista.aviso(ex.getMessage());
            vista.enfocarDocumento();
        }
    }

    private void limpiarCliente() {
        clienteActual = null;
        direcciones = new ArrayList<>();
        vista.mostrarCliente("(sin cliente)");
        vista.mostrarDirecciones(direcciones);
        actualizarResumen();
    }

    public void agregarProducto(int indiceProducto, int cantidad) {
        try {
            EProducto p = indiceProducto >= 0 && indiceProducto < productos.size()
                    ? productos.get(indiceProducto) : null;
            nPedido.agregarProducto(p, cantidad);
            refrescarDetalle();
        } catch (NegocioException ex) {
            reglaIncumplida(ex);
        }
    }

    public void quitarProducto(int fila) {
        try {
            nPedido.quitarProducto(fila);
            refrescarDetalle();
        } catch (NegocioException ex) {
            reglaIncumplida(ex);
        }
    }

    private void refrescarDetalle() {
        vista.mostrarDetalle(nPedido.getDetalle());
        vista.setEnvases(nPedido.getTotalUnidades()); // por defecto, un envase prestado por unidad
        actualizarResumen();
    }

    /** Recalcula el cobro con el patrón Decorator y lo muestra en la vista. */
    public void actualizarResumen() {
        int idx = vista.getDireccionSeleccionada();
        double delivery = idx >= 0 && idx < direcciones.size() ? direcciones.get(idx).getTarifaDelivery() : 0;
        Cobro cobro = nPedido.calcularCobro(delivery, vista.getEnvases());
        vista.mostrarResumen(cobro.descripcion()
                + "\n   ------------------------------------------\n"
                + String.format(Locale.US, "   %-30s S/ %9.2f", "TOTAL A COBRAR", cobro.calcularMonto()));
    }

    public void registrar(String modalidad) {
        int idx = vista.getDireccionSeleccionada();
        int idDireccion = idx >= 0 && idx < direcciones.size() ? direcciones.get(idx).getIdDireccion() : 0;
        int idCliente = clienteActual == null ? 0 : clienteActual.getIdcliente();
        int envases = vista.getEnvases();
        try {
            nPedido.validar(idCliente, idDireccion, modalidad, envases);
            if (!vista.confirmar("Confirmar", "¿Registrar el pedido?")) {
                return;
            }
            int idUsuario = Sesion.getInstance().getUsuario().getIdUsuario();
            double[] r = servicio.registrar(idCliente, idDireccion, modalidad, envases, idUsuario,
                    nPedido.getDetalle());
            String msg = String.format(Locale.US,
                    "Pedido N° %d registrado correctamente.\nTotal: S/ %.2f\nAdelanto requerido: S/ %.2f",
                    (int) r[0], r[1], r[2]);
            if (r[2] > 0) {
                msg += "\n\nRecuerde cobrar el adelanto en \"Registrar pago\".";
            }
            vista.informar("Listo", msg);
            nuevo();
            cargarProductos();   // el stock cambió
        } catch (NegocioException ex) {
            reglaIncumplida(ex);
        }
    }

    public void nuevo() {
        nPedido.reiniciar();
        vista.mostrarDetalle(nPedido.getDetalle());
        vista.reiniciarFormulario();
        limpiarCliente();
    }
}
