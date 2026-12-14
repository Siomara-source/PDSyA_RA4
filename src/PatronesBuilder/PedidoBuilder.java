package patronesbuilder;

import Entidades.EPedido;

public interface PedidoBuilder {

    PedidoBuilder reiniciar();

    PedidoBuilder conCliente(int idCliente);

    PedidoBuilder conDireccion(int idDireccion);

    PedidoBuilder conUsuario(int idUsuario);

    PedidoBuilder conModalidadPago(String modalidad);

    PedidoBuilder conEnvasesPrestados(int envases);

    PedidoBuilder agregarProducto(int idProducto, String nombre, double precio, int cantidad);

    PedidoBuilder quitarProducto(int idProducto);

    EPedido build();
}
