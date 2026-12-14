package Negocio;

import Datos.DPedido;
import Entidades.EDetallePedido;
import Entidades.EDireccion;
import Entidades.EPedido;
import Entidades.EProducto;
import Util.Sesion;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import patronesbuilder.ConcretePedidoBuilder;
import patronesdecorator.Cobro;
import patronesdecorator.CobroBase;
import patronesdecorator.ConGarantiaEnvase;
import patronesdecorator.ConRecargoDelivery;


public class NPedido {

    private final DPedido dPedido = new DPedido();
    private final ConcretePedidoBuilder builder = new ConcretePedidoBuilder(); // PATRÓN BUILDER
    private double garantiaPorEnvase = 0;

    public void cargarParametros() throws SQLException {
        garantiaPorEnvase = dPedido.obtenerParametro("GARANTIA_ENVASE");
    }

    public void setGarantiaPorEnvase(double garantiaPorEnvase) {
        this.garantiaPorEnvase = garantiaPorEnvase;
    }

    public double obtenerParametro(String clave) throws SQLException {
        return dPedido.obtenerParametro(clave);
    }

    public ArrayList<EDireccion> listarDirecciones(int idCliente) throws SQLException {
        return dPedido.listarDirecciones(idCliente);
    }

    
    public void agregarProducto(EProducto p, int cantidad) throws NegocioException {
        if (p == null) {
            throw new NegocioException("Seleccione un producto.");
        }
        if (cantidad <= 0) {
            throw new NegocioException("La cantidad debe ser mayor a cero.");
        }
        int yaAgregado = 0;
        for (EDetallePedido d : builder.getDetalle()) {
            if (d.getIdProducto() == p.getIdProducto()) {
                yaAgregado = d.getCantidad();
            }
        }
        if (yaAgregado + cantidad > p.getStock()) {
            throw new NegocioException("Stock insuficiente. Disponible: " + p.getStock()
                    + (yaAgregado > 0 ? " (ya agregó " + yaAgregado + ")" : ""));
        }
        builder.agregarProducto(p.getIdProducto(), p.getNombreProducto(), p.getPrecioVenta(), cantidad);
    }

    public void quitarProducto(int posicion) throws NegocioException {
        if (posicion < 0 || posicion >= builder.getDetalle().size()) {
            throw new NegocioException("Seleccione una línea de la tabla para quitarla.");
        }
        builder.quitarProducto(builder.getDetalle().get(posicion).getIdProducto());
    }

    public List<EDetallePedido> getDetalle() {
        return builder.getDetalle();
    }

    public int getTotalUnidades() {
        return builder.getTotalUnidades();
    }

    public void reiniciar() {
        builder.reiniciar();
    }

    public Cobro calcularCobro(double tarifaDelivery, int envasesPrestados) {
        Cobro cobro = new CobroBase(builder.getSubtotal());
        cobro = new ConRecargoDelivery(cobro, tarifaDelivery);
        cobro = new ConGarantiaEnvase(cobro, envasesPrestados, garantiaPorEnvase);
        return cobro;
    }

    private int idUsuarioSesion() {
        return Sesion.getInstance().getUsuario() == null ? 0
                : Sesion.getInstance().getUsuario().getIdUsuario();
    }

    private EPedido armar(int idCliente, int idDireccion, String modalidad, int envases, int idUsuario)
            throws NegocioException {
        if (idCliente <= 0) {
            throw new NegocioException("Busque y seleccione un cliente.");
        }
        if (idDireccion <= 0) {
            throw new NegocioException("Seleccione la dirección de entrega.");
        }
        try {
            return builder
                    .conCliente(idCliente)
                    .conDireccion(idDireccion)
                    .conUsuario(idUsuario)
                    .conModalidadPago(modalidad)
                    .conEnvasesPrestados(envases)
                    .build();
        } catch (IllegalStateException ex) {
            throw new NegocioException(ex.getMessage());
        }
    }

    public void validar(int idCliente, int idDireccion, String modalidad, int envases)
            throws NegocioException {
        armar(idCliente, idDireccion, modalidad, envases, idUsuarioSesion());
    }

    public double[] registrar(int idCliente, int idDireccion, String modalidad, int envases)
            throws NegocioException, SQLException {
        return registrar(idCliente, idDireccion, modalidad, envases, idUsuarioSesion());
    }

    public double[] registrar(int idCliente, int idDireccion, String modalidad, int envases, int idUsuario)
            throws NegocioException, SQLException {
        EPedido pedido = armar(idCliente, idDireccion, modalidad, envases, idUsuario);
        int idPedido = dPedido.registrar(pedido);
        double[] t = dPedido.totalYAdelanto(idPedido);
        return new double[]{idPedido, t[0], t[1]};
    }
}
