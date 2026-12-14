package Microservicios;

import Entidades.EPedidoInfo;
import Negocio.NPago;
import Negocio.NegocioException;
import Util.Config;
import Util.ItemCombo;
import Util.Json;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import patronesfactory.Comprobante;

/**
 * MICROSERVICIO DE PAGOS (puerto 8081).
 * Responsabilidad: cobrar pedidos y emitir comprobantes.
 * Reutiliza la lógica de Negocio (NPago) y los patrones Adapter (Yape),
 * Factory Method (boleta/factura) y Singleton (numeración).
 *
 *   GET  /medios-pago
 *   GET  /pedidos/{id}          estado de cuenta del pedido
 *   GET  /pedidos/{id}/pagos    pagos registrados
 *   POST /pagos                 registra un pago
 *   POST /comprobantes          emite boleta o factura
 */
public class ServicioPagos {

    static Map<String, Object> pedidoAMapa(EPedidoInfo i) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("idPedido", i.getIdPedido());
        m.put("idCliente", i.getIdCliente());
        m.put("cliente", i.getCliente());
        m.put("tipoCliente", i.getTipoCliente());
        m.put("estado", i.getEstado());
        m.put("modalidadPago", i.getModalidadPago());
        m.put("total", i.getTotal());
        m.put("adelantoRequerido", i.getAdelantoRequerido());
        m.put("pagadoNeto", i.getPagadoNeto());
        m.put("saldo", i.getSaldo());
        return m;
    }

    public static void main(String[] args) throws Exception {
        NPago nPago = new NPago();
        ServidorBase s = new ServidorBase("pagos", Config.PUERTO_PAGOS, 1);

        s.ruta("GET", "/medios-pago", p -> {
            List<Object> lista = new ArrayList<>();
            for (ItemCombo m : nPago.listarMedios()) {
                Map<String, Object> o = new LinkedHashMap<>();
                o.put("id", m.getId());
                o.put("nombre", m.getTexto());
                lista.add(o);
            }
            return lista;
        });

        s.ruta("GET", "/pedidos/{id}", p -> pedidoAMapa(nPago.consultarPedido(p.parametroEntero("id"))));

        s.ruta("GET", "/pedidos/{id}/pagos", p -> {
            List<Object> lista = new ArrayList<>();
            for (Object[] f : nPago.listarPagos(p.parametroEntero("id"))) {
                Map<String, Object> o = new LinkedHashMap<>();
                o.put("idPago", f[0]);
                o.put("medio", f[1]);
                o.put("tipo", f[2]);
                o.put("momento", f[3]);
                o.put("monto", f[4]);
                o.put("fecha", f[5]);
                lista.add(o);
            }
            return lista;
        });

        s.ruta("POST", "/pagos", p -> {
            Map<String, Object> b = p.cuerpo();
            int idPedido = Json.entero(b, "idPedido");
            int idMedio = Json.entero(b, "idMedioPago");
            double monto = Json.decimal(b, "monto");
            String momento = Json.texto(b, "momento");

            EPedidoInfo pedido = nPago.consultarPedido(idPedido);   // saldo real, leído de la BD
            ItemCombo medio = null;
            for (ItemCombo m : nPago.listarMedios()) {
                if (m.getId() == idMedio) {
                    medio = m;
                    break;
                }
            }
            if (medio == null) {
                throw new NegocioException("El medio de pago indicado no existe.");
            }
            EPedidoInfo actualizado = nPago.registrarPago(pedido, medio, monto, momento);
            return new ServidorBase.Respuesta(201, pedidoAMapa(actualizado));
        });

        s.ruta("POST", "/comprobantes", p -> {
            EPedidoInfo info = nPago.consultarPedido(Json.entero(p.cuerpo(), "idPedido"));
            Comprobante c = nPago.emitirComprobante(info);
            Map<String, Object> o = new LinkedHashMap<>();
            o.put("tipo", c.getTipo());
            o.put("numero", c.getNumeroCompleto());
            o.put("texto", c.texto(info.getIdPedido(), info.getTotal()));
            return new ServidorBase.Respuesta(201, o);
        });

        s.iniciar();
        Registro.anunciar("pagos", "http://localhost:" + Config.PUERTO_PAGOS);
    }
}
