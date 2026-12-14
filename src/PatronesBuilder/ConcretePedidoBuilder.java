package patronesbuilder;

import Entidades.EDetallePedido;
import Entidades.EPedido;
import java.util.List;

public class ConcretePedidoBuilder implements PedidoBuilder {

    private EPedido pedido = new EPedido();

    @Override
    public PedidoBuilder reiniciar() {
        pedido = new EPedido();
        return this;
    }

    @Override
    public PedidoBuilder conCliente(int idCliente) {
        pedido.setIdCliente(idCliente);
        return this;
    }

    @Override
    public PedidoBuilder conDireccion(int idDireccion) {
        pedido.setIdDireccion(idDireccion);
        return this;
    }

    @Override
    public PedidoBuilder conUsuario(int idUsuario) {
        pedido.setIdUsuario(idUsuario);
        return this;
    }

    @Override
    public PedidoBuilder conModalidadPago(String modalidad) {
        pedido.setModalidadPago(modalidad);
        return this;
    }

    @Override
    public PedidoBuilder conEnvasesPrestados(int envases) {
        pedido.setEnvasesPrestados(envases);
        return this;
    }

    @Override
    public PedidoBuilder agregarProducto(int idProducto, String nombre, double precio, int cantidad) {
        for (EDetallePedido d : pedido.getDetalle()) {
            if (d.getIdProducto() == idProducto) { // si ya está, se suma la cantidad
                d.setCantidad(d.getCantidad() + cantidad);
                return this;
            }
        }
        pedido.getDetalle().add(new EDetallePedido(idProducto, nombre, precio, cantidad));
        return this;
    }

    @Override
    public PedidoBuilder quitarProducto(int idProducto) {
        pedido.getDetalle().removeIf(d -> d.getIdProducto() == idProducto);
        return this;
    }

    @Override
    public EPedido build() {
        if (pedido.getIdCliente() <= 0) {
            throw new IllegalStateException("Falta seleccionar el cliente.");
        }
        if (pedido.getIdDireccion() <= 0) {
            throw new IllegalStateException("Falta seleccionar la dirección de entrega.");
        }
        if (pedido.getIdUsuario() <= 0) {
            throw new IllegalStateException("No hay un usuario con sesión iniciada.");
        }
        if (pedido.getModalidadPago() == null) {
            throw new IllegalStateException("Falta elegir la modalidad de pago.");
        }
        if (pedido.getDetalle().isEmpty()) {
            throw new IllegalStateException("Agregue al menos un producto al pedido.");
        }
        return pedido;
    }

    public List<EDetallePedido> getDetalle() {
        return pedido.getDetalle();
    }

    public double getSubtotal() {
        return pedido.getSubtotal();
    }

    public int getTotalUnidades() {
        return pedido.getTotalUnidades();
    }
}
