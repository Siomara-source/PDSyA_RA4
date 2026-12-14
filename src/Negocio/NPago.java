package Negocio;

import Datos.DCliente;
import Datos.DPago;
import Entidades.ECliente;
import Entidades.EPedidoInfo;
import Util.ItemCombo;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import patronesadapter.IMedioPago;
import patronesadapter.MedioPagoDirecto;
import patronesadapter.ServicioYape;
import patronesadapter.YapeAdapter;
import patronesfactory.BoletaCreator;
import patronesfactory.Comprobante;
import patronesfactory.ComprobanteCreator;
import patronesfactory.FacturaCreator;

/**
 * Reglas de negocio de pagos. Usa el patrón Adapter (medios de pago) y el
 * patrón Factory Method (boleta o factura).
 */
public class NPago {

    private static final double TOLERANCIA = 0.001;
    private final DPago dPago = new DPago();
    private final DCliente dCliente = new DCliente();

    public ArrayList<ItemCombo> listarMedios() throws SQLException {
        return dPago.listarMediosPago();
    }

    public EPedidoInfo consultarPedido(int idPedido) throws NegocioException, SQLException {
        EPedidoInfo info = dPago.consultarPedido(idPedido);
        if (info == null) {
            throw new NegocioException("No existe el pedido N° " + idPedido + ".");
        }
        return info;
    }

    public List<Object[]> listarPagos(int idPedido) throws SQLException {
        return dPago.listarPagos(idPedido);
    }

    public boolean puedePagar(EPedidoInfo info) {
        return !"CANCELADO".equals(info.getEstado()) && info.getSaldo() > TOLERANCIA;
    }

    /** Sugerencia: primero el adelanto pendiente; si ya está cubierto, el saldo. */
    public double montoSugerido(EPedidoInfo info) {
        double adelantoPendiente = Math.max(info.getAdelantoRequerido() - info.getPagadoNeto(), 0);
        return adelantoPendiente > 0 ? adelantoPendiente : info.getSaldo();
    }

    public String momentoSugerido(EPedidoInfo info) {
        return info.getAdelantoRequerido() - info.getPagadoNeto() > 0 ? "ANTICIPADO" : "CONTRAENTREGA";
    }

    /** ADAPTER: el sistema trata igual a todos los medios gracias a IMedioPago. */
    private IMedioPago crearMedio(String nombreMedio) {
        if ("Yape".equalsIgnoreCase(nombreMedio)) {
            return new YapeAdapter(new ServicioYape());
        }
        return new MedioPagoDirecto();
    }

    /** Valida, procesa con el medio elegido y registra. Devuelve el pedido actualizado. */
    public EPedidoInfo registrarPago(EPedidoInfo pedido, ItemCombo medio, double monto, String momento)
            throws NegocioException, SQLException {
        if (pedido == null) {
            throw new NegocioException("Busque primero un pedido.");
        }
        if (medio == null) {
            throw new NegocioException("Seleccione el medio de pago.");
        }
        monto = Math.round(monto * 100.0) / 100.0;
        if (monto <= 0) {
            throw new NegocioException("El monto debe ser mayor a cero.");
        }
        if (monto > pedido.getSaldo() + TOLERANCIA) {
            throw new NegocioException(String.format(java.util.Locale.US,
                    "El monto excede el saldo del pedido (S/ %.2f).", pedido.getSaldo()));
        }
        if (!crearMedio(medio.getTexto()).procesarPago(monto)) {
            throw new NegocioException("El medio de pago rechazó la operación.");
        }
        dPago.registrarPago(pedido.getIdPedido(), medio.getId(), monto, momento);
        return dPago.consultarPedido(pedido.getIdPedido());
    }

    public boolean estaPagadoCompleto(EPedidoInfo info) {
        return info.getSaldo() <= TOLERANCIA;
    }

    /** FACTORY METHOD: las empresas reciben factura; el resto, boleta. */
    public Comprobante emitirComprobante(EPedidoInfo info) throws NegocioException, SQLException {
        ECliente cliente = null;
        for (ECliente c : dCliente.listarClientes()) {
            if (c.getIdcliente() == info.getIdCliente()) {
                cliente = c;
                break;
            }
        }
        if (cliente == null) {
            throw new NegocioException("No se pudo emitir el comprobante: cliente no encontrado.");
        }
        ComprobanteCreator creador = "Empresa".equalsIgnoreCase(info.getTipoCliente())
                ? new FacturaCreator() : new BoletaCreator();
        try {
            return creador.emitir(cliente);
        } catch (IllegalArgumentException ex) {
            throw new NegocioException(ex.getMessage());
        }
    }
}
