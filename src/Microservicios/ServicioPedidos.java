package Microservicios;

import Entidades.ECliente;
import Entidades.EDireccion;
import Entidades.EProducto;
import Negocio.NCliente;
import Negocio.NInventario;
import Negocio.NPedido;
import Negocio.NProducto;
import Negocio.NegocioException;
import Util.Config;
import Util.Json;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * MICROSERVICIO DE PEDIDOS E INVENTARIO (puerto 8082).
 * Responsabilidad: catálogo de productos, clientes para pedidos, registro de
 * pedidos y consulta de inventario. Usa NPedido (Builder + Decorator).
 *
 *   GET  /productos
 *   GET  /clientes/buscar?tipoDoc=DNI&documento=...
 *   GET  /clientes/{id}/direcciones
 *   GET  /parametros/{clave}
 *   POST /ordenes                      registra un pedido
 *   GET  /inventario[?soloBajo=true]
 *   GET  /inventario/stock-bajo
 */
public class ServicioPedidos {

    static Map<String, Object> productoAMapa(EProducto p) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("idProducto", p.getIdProducto());
        m.put("nombreProducto", p.getNombreProducto());
        m.put("tipoAgua", p.getTipoAgua());
        m.put("capacidadLitros", p.getCapacidadLitros());
        m.put("precioVenta", p.getPrecioVenta());
        m.put("stock", p.getStock());
        m.put("estado", p.getEstado());
        return m;
    }

    static Map<String, Object> clienteAMapa(ECliente c) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("idCliente", c.getIdcliente());
        m.put("nombre", c.getNombre());
        m.put("tipoCliente", c.getTipoCliente());
        m.put("idTipoCliente", c.getIdTipoCliente());
        m.put("tipoDocumento", c.getTipoDocumento());
        m.put("documento", c.getDocumento());
        m.put("correo", c.getCorreo());
        m.put("estado", c.getEstado());
        return m;
    }

    static Map<String, Object> direccionAMapa(EDireccion d) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("idDireccion", d.getIdDireccion());
        m.put("etiqueta", d.getEtiqueta());
        m.put("direccion", d.getDireccion());
        m.put("nombreZona", d.getNombreZona());
        m.put("tarifaDelivery", d.getTarifaDelivery());
        return m;
    }

    public static void main(String[] args) throws Exception {
        NProducto nProducto = new NProducto();
        NCliente nCliente = new NCliente();
        NInventario nInventario = new NInventario();
        ServidorBase s = new ServidorBase("pedidos", Config.PUERTO_PEDIDOS, 1);

        s.ruta("GET", "/productos", p -> {
            List<Object> lista = new ArrayList<>();
            for (EProducto x : nProducto.listarActivos()) {
                lista.add(productoAMapa(x));
            }
            return lista;
        });

        s.ruta("GET", "/clientes/buscar", p -> {
            String tipoDoc = p.consulta("tipoDoc");
            return clienteAMapa(nCliente.buscarParaPedido(tipoDoc == null ? "DNI" : tipoDoc, p.consulta("documento")));
        });

        s.ruta("GET", "/clientes/{id}/direcciones", p -> {
            List<Object> lista = new ArrayList<>();
            for (EDireccion d : new NPedido().listarDirecciones(p.parametroEntero("id"))) {
                lista.add(direccionAMapa(d));
            }
            return lista;
        });

        s.ruta("GET", "/parametros/{clave}", p -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("clave", p.parametro("clave"));
            m.put("valor", new NPedido().obtenerParametro(p.parametro("clave")));
            return m;
        });

        // Cada petición crea su propio NPedido: el servicio no guarda estado entre llamadas (stateless).
        s.ruta("POST", "/ordenes", p -> {
            Map<String, Object> b = p.cuerpo();
            List<Object> detalle = Json.lista(b, "detalle");
            if (detalle.isEmpty()) {
                throw new NegocioException("Agregue al menos un producto al pedido.");
            }
            List<EProducto> activos = nProducto.listarActivos();
            NPedido pedido = new NPedido();
            for (Object item : detalle) {
                @SuppressWarnings("unchecked")
                Map<String, Object> linea = (Map<String, Object>) item;
                int idProducto = Json.entero(linea, "idProducto");
                int cantidad = Json.entero(linea, "cantidad");
                EProducto prod = null;
                for (EProducto a : activos) {         // el precio se toma de la BD, nunca del cliente
                    if (a.getIdProducto() == idProducto) {
                        prod = a;
                        break;
                    }
                }
                if (prod == null) {
                    throw new NegocioException("El producto N° " + idProducto + " no existe o está inactivo.");
                }
                pedido.agregarProducto(prod, cantidad);
            }
            double[] r = pedido.registrar(Json.entero(b, "idCliente"), Json.entero(b, "idDireccion"),
                    Json.texto(b, "modalidadPago"), Json.entero(b, "envasesPrestados"), Json.entero(b, "idUsuario"));
            Map<String, Object> o = new LinkedHashMap<>();
            o.put("idPedido", (int) r[0]);
            o.put("total", r[1]);
            o.put("adelantoRequerido", r[2]);
            return new ServidorBase.Respuesta(201, o);
        });

        s.ruta("GET", "/inventario", p -> {
            boolean soloBajo = "true".equalsIgnoreCase(p.consulta("soloBajo"));
            List<Object> lista = new ArrayList<>();
            for (Object[] f : nInventario.listarStock(soloBajo)) {
                Map<String, Object> o = new LinkedHashMap<>();
                o.put("idProducto", f[0]);
                o.put("nombreProducto", f[1]);
                o.put("tipoAgua", f[2]);
                o.put("capacidadLitros", f[3]);
                o.put("precioVenta", f[4]);
                o.put("stock", f[5]);
                o.put("stockMinimo", f[6]);
                o.put("estado", f[7]);
                lista.add(o);
            }
            return lista;
        });

        s.ruta("GET", "/inventario/stock-bajo", p -> {
            Map<String, Object> o = new LinkedHashMap<>();
            o.put("cantidad", nInventario.contarStockBajo());
            return o;
        });

        s.iniciar();
        Registro.anunciar("pedidos", "http://localhost:" + Config.PUERTO_PEDIDOS);
    }
}
