package Remoto;

import Entidades.EPedidoInfo;
import Negocio.NPago;
import Negocio.NegocioException;
import Util.ItemCombo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Proxy del microservicio de Pagos para la app de escritorio.
 * Ofrece los mismos métodos que NPago, pero las operaciones con datos se
 * ejecutan en el servicio (GET/POST vía API Gateway). Las reglas puras
 * (sin acceso a datos) se reutilizan de NPago.
 */
public class PagoRemoto {

    private static final String SERVICIO = "pagos";

    /** Resultado de emitir un comprobante en el servicio. */
    public static final class ComprobanteEmitido {

        public final String tipo;
        public final String numero;
        public final String texto;

        ComprobanteEmitido(String tipo, String numero, String texto) {
            this.tipo = tipo;
            this.numero = numero;
            this.texto = texto;
        }
    }

    private final NPago reglas = new NPago(); // solo para reglas puras (no consulta la BD desde la app)

    public List<ItemCombo> listarMedios() throws NegocioException {
        List<ItemCombo> medios = new ArrayList<>();
        for (Object o : (List<?>) ClienteApi.get(SERVICIO, "/medios-pago")) {
            Map<String, Object> m = ClienteApi.mapa(o);
            medios.add(new ItemCombo(ClienteApi.entero(m, "id"), ClienteApi.texto(m, "nombre")));
        }
        return medios;
    }

    public EPedidoInfo consultarPedido(int idPedido) throws NegocioException {
        return aPedido(ClienteApi.mapa(ClienteApi.get(SERVICIO, "/pedidos/" + idPedido)));
    }

    public List<Object[]> listarPagos(int idPedido) throws NegocioException {
        List<Object[]> filas = new ArrayList<>();
        for (Object o : (List<?>) ClienteApi.get(SERVICIO, "/pedidos/" + idPedido + "/pagos")) {
            Map<String, Object> m = ClienteApi.mapa(o);
            filas.add(new Object[]{ClienteApi.entero(m, "idPago"), ClienteApi.texto(m, "medio"),
                ClienteApi.texto(m, "tipo"), ClienteApi.texto(m, "momento"),
                ClienteApi.decimal(m, "monto"), ClienteApi.texto(m, "fecha")});
        }
        return filas;
    }

    public EPedidoInfo registrarPago(EPedidoInfo pedido, ItemCombo medio, double monto, String momento)
            throws NegocioException {
        if (pedido == null) {
            throw new NegocioException("Busque primero un pedido.");
        }
        if (medio == null) {
            throw new NegocioException("Seleccione el medio de pago.");
        }
        Map<String, Object> cuerpo = new LinkedHashMap<>();
        cuerpo.put("idPedido", pedido.getIdPedido());
        cuerpo.put("idMedioPago", medio.getId());
        cuerpo.put("monto", monto);
        cuerpo.put("momento", momento);
        return aPedido(ClienteApi.mapa(ClienteApi.post(SERVICIO, "/pagos", cuerpo)));
    }

    public ComprobanteEmitido emitirComprobante(EPedidoInfo info) throws NegocioException {
        Map<String, Object> cuerpo = new LinkedHashMap<>();
        cuerpo.put("idPedido", info.getIdPedido());
        Map<String, Object> r = ClienteApi.mapa(ClienteApi.post(SERVICIO, "/comprobantes", cuerpo));
        return new ComprobanteEmitido(ClienteApi.texto(r, "tipo"), ClienteApi.texto(r, "numero"),
                ClienteApi.texto(r, "texto"));
    }

    // ---- reglas puras (sin datos) ----
    public boolean puedePagar(EPedidoInfo info) {
        return reglas.puedePagar(info);
    }

    public double montoSugerido(EPedidoInfo info) {
        return reglas.montoSugerido(info);
    }

    public String momentoSugerido(EPedidoInfo info) {
        return reglas.momentoSugerido(info);
    }

    public boolean estaPagadoCompleto(EPedidoInfo info) {
        return reglas.estaPagadoCompleto(info);
    }

    private static EPedidoInfo aPedido(Map<String, Object> m) {
        EPedidoInfo i = new EPedidoInfo();
        i.setIdPedido(ClienteApi.entero(m, "idPedido"));
        i.setIdCliente(ClienteApi.entero(m, "idCliente"));
        i.setCliente(ClienteApi.texto(m, "cliente"));
        i.setTipoCliente(ClienteApi.texto(m, "tipoCliente"));
        i.setEstado(ClienteApi.texto(m, "estado"));
        i.setModalidadPago(ClienteApi.texto(m, "modalidadPago"));
        i.setTotal(ClienteApi.decimal(m, "total"));
        i.setAdelantoRequerido(ClienteApi.decimal(m, "adelantoRequerido"));
        i.setPagadoNeto(ClienteApi.decimal(m, "pagadoNeto"));
        i.setSaldo(ClienteApi.decimal(m, "saldo"));
        return i;
    }
}
