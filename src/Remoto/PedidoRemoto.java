package Remoto;

import Entidades.ECliente;
import Entidades.EDetallePedido;
import Entidades.EDireccion;
import Entidades.EProducto;
import Negocio.NegocioException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Proxy del microservicio de Pedidos para la app de escritorio (vía API Gateway). */
public class PedidoRemoto {

    private static final String SERVICIO = "pedidos";

    public List<EProducto> listarProductosActivos() throws NegocioException {
        List<EProducto> lista = new ArrayList<>();
        for (Object o : (List<?>) ClienteApi.get(SERVICIO, "/productos")) {
            Map<String, Object> m = ClienteApi.mapa(o);
            EProducto p = new EProducto();
            p.setIdProducto(ClienteApi.entero(m, "idProducto"));
            p.setNombreProducto(ClienteApi.texto(m, "nombreProducto"));
            p.setTipoAgua(ClienteApi.texto(m, "tipoAgua"));
            p.setCapacidadLitros(ClienteApi.decimal(m, "capacidadLitros"));
            p.setPrecioVenta(ClienteApi.decimal(m, "precioVenta"));
            p.setStock(ClienteApi.entero(m, "stock"));
            p.setEstado(ClienteApi.texto(m, "estado"));
            lista.add(p);
        }
        return lista;
    }

    public ECliente buscarClienteParaPedido(String tipoDoc, String documento) throws NegocioException {
        String ruta = "/clientes/buscar?tipoDoc=" + URLEncoder.encode(tipoDoc == null ? "" : tipoDoc, StandardCharsets.UTF_8)
                + "&documento=" + URLEncoder.encode(documento == null ? "" : documento, StandardCharsets.UTF_8);
        Map<String, Object> m = ClienteApi.mapa(ClienteApi.get(SERVICIO, ruta));
        ECliente c = new ECliente();
        c.setIdcliente(ClienteApi.entero(m, "idCliente"));
        c.setNombre(ClienteApi.texto(m, "nombre"));
        c.setTipoCliente(ClienteApi.texto(m, "tipoCliente"));
        c.setIdTipoCliente(ClienteApi.entero(m, "idTipoCliente"));
        c.setTipoDocumento(ClienteApi.texto(m, "tipoDocumento"));
        c.setDocumento(ClienteApi.texto(m, "documento"));
        c.setCorreo(ClienteApi.texto(m, "correo"));
        c.setEstado(ClienteApi.texto(m, "estado"));
        return c;
    }

    public List<EDireccion> listarDirecciones(int idCliente) throws NegocioException {
        List<EDireccion> lista = new ArrayList<>();
        for (Object o : (List<?>) ClienteApi.get(SERVICIO, "/clientes/" + idCliente + "/direcciones")) {
            Map<String, Object> m = ClienteApi.mapa(o);
            EDireccion d = new EDireccion();
            d.setIdDireccion(ClienteApi.entero(m, "idDireccion"));
            d.setEtiqueta(ClienteApi.texto(m, "etiqueta"));
            d.setDireccion(ClienteApi.texto(m, "direccion"));
            d.setNombreZona(ClienteApi.texto(m, "nombreZona"));
            d.setTarifaDelivery(ClienteApi.decimal(m, "tarifaDelivery"));
            lista.add(d);
        }
        return lista;
    }

    public double obtenerGarantiaEnvase() throws NegocioException {
        Map<String, Object> m = ClienteApi.mapa(ClienteApi.get(SERVICIO, "/parametros/GARANTIA_ENVASE"));
        return ClienteApi.decimal(m, "valor");
    }

    /** Devuelve {idPedido, total, adelantoRequerido}. El servicio vuelve a validar stock y precios. */
    public double[] registrar(int idCliente, int idDireccion, String modalidad, int envases,
                              int idUsuario, List<EDetallePedido> detalle) throws NegocioException {
        Map<String, Object> cuerpo = new LinkedHashMap<>();
        cuerpo.put("idCliente", idCliente);
        cuerpo.put("idDireccion", idDireccion);
        cuerpo.put("idUsuario", idUsuario);
        cuerpo.put("modalidadPago", modalidad);
        cuerpo.put("envasesPrestados", envases);
        List<Object> lineas = new ArrayList<>();
        for (EDetallePedido d : detalle) {
            Map<String, Object> l = new LinkedHashMap<>();
            l.put("idProducto", d.getIdProducto());
            l.put("cantidad", d.getCantidad());
            lineas.add(l);
        }
        cuerpo.put("detalle", lineas);
        Map<String, Object> r = ClienteApi.mapa(ClienteApi.post(SERVICIO, "/ordenes", cuerpo));
        return new double[]{ClienteApi.entero(r, "idPedido"), ClienteApi.decimal(r, "total"),
            ClienteApi.decimal(r, "adelantoRequerido")};
    }
}
