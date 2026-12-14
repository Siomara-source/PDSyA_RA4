package Controlador;

import Entidades.EPedidoInfo;
import Negocio.NegocioException;
import Remoto.PagoRemoto;
import Util.ItemCombo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Controlador del registro de pagos y emisión de comprobantes.
 * Los datos y operaciones de pago los atiende el MICROSERVICIO DE PAGOS
 * (a través del API Gateway) mediante PagoRemoto.
 */
public class CtrlPago extends CtrlBase<CtrlPago.IVistaPago> {

    public interface IVistaPago extends IVistaBase {

        void mostrarMedios(List<ItemCombo> medios);

        void mostrarInfo(String texto);

        void mostrarPagos(List<Object[]> pagos);

        void habilitarPago(boolean habilitado);

        void sugerir(String monto, String momento);

        void limpiarPedido();

        void enfocarPedido();

        void enfocarMonto();
    }

    private final PagoRemoto servicio = new PagoRemoto();
    private List<ItemCombo> medios = new ArrayList<>();
    private EPedidoInfo pedidoActual = null;

    public CtrlPago(IVistaPago vista) {
        super(vista);
    }

    public boolean autorizado() {
        return autorizado("REGISTRAR_PAGO", "Su rol no tiene permiso para registrar pagos.");
    }

    public void iniciar() {
        try {
            medios = servicio.listarMedios();
            vista.mostrarMedios(medios);
        } catch (NegocioException ex) {
            reglaIncumplida(ex);
        }
    }

    public void buscarPedido(String texto) {
        int id;
        try {
            id = Integer.parseInt(texto.trim());
        } catch (NumberFormatException ex) {
            vista.aviso("Ingrese un número de pedido válido.");
            vista.enfocarPedido();
            return;
        }
        try {
            mostrarPedido(servicio.consultarPedido(id));
        } catch (NegocioException ex) {
            pedidoActual = null;
            vista.limpiarPedido();
            vista.aviso(ex.getMessage());
        }
    }

    private void mostrarPedido(EPedidoInfo info) throws NegocioException {
        pedidoActual = info;
        vista.mostrarInfo(String.format(Locale.US,
                "Pedido N° %d      Estado: %s%n"
                + "Cliente:  %s (%s)%n"
                + "Modalidad: %s%n"
                + "-----------------------------------%n"
                + "Total:             S/ %9.2f%n"
                + "Adelanto requerido: S/ %9.2f%n"
                + "Pagado:            S/ %9.2f%n"
                + "SALDO:             S/ %9.2f",
                info.getIdPedido(), info.getEstado(), info.getCliente(), info.getTipoCliente(),
                info.getModalidadPago(), info.getTotal(), info.getAdelantoRequerido(),
                info.getPagadoNeto(), info.getSaldo()));
        vista.mostrarPagos(servicio.listarPagos(info.getIdPedido()));

        boolean puedePagar = servicio.puedePagar(info);
        vista.habilitarPago(puedePagar);
        vista.sugerir(puedePagar ? String.format(Locale.US, "%.2f", servicio.montoSugerido(info)) : "",
                servicio.momentoSugerido(info));

        if ("CANCELADO".equals(info.getEstado())) {
            vista.aviso("El pedido está CANCELADO, no se puede pagar.");
        } else if (servicio.estaPagadoCompleto(info)) {
            vista.aviso("El pedido ya está pagado por completo.");
        }
    }

    public void registrarPago(int indiceMedio, String montoTexto, String momento) {
        double monto;
        try {
            monto = Double.parseDouble(montoTexto.trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            vista.aviso("Ingrese un monto válido (ejemplo: 25.50).");
            vista.enfocarMonto();
            return;
        }
        ItemCombo medio = indiceMedio >= 0 && indiceMedio < medios.size() ? medios.get(indiceMedio) : null;
        try {
            EPedidoInfo actualizado = servicio.registrarPago(pedidoActual, medio, monto, momento);
            vista.informar("Listo", String.format(Locale.US, "Pago de S/ %.2f registrado correctamente.",
                    Math.round(monto * 100.0) / 100.0));
            mostrarPedido(actualizado);
            if (servicio.estaPagadoCompleto(actualizado)) {
                PagoRemoto.ComprobanteEmitido c = servicio.emitirComprobante(actualizado);
                vista.informar(c.tipo + " emitida", c.texto);
            }
        } catch (NegocioException ex) {
            reglaIncumplida(ex);
        }
    }
}
