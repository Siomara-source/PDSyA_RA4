package Microservicios;

import Util.Config;
import Util.Json;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * SERVICE DISCOVERY (puerto 8761).
 * Los microservicios se registran aquí y el API Gateway consulta dónde
 * está cada uno. Un servicio se considera vivo (UP) si envió un latido
 * en los últimos 3 periodos.
 */
public class ServicioDescubrimiento {

    private static final class Entrada {

        final String url;
        final long ultimoLatido;

        Entrada(String url, long ultimoLatido) {
            this.url = url;
            this.ultimoLatido = ultimoLatido;
        }
    }

    private static final Map<String, Entrada> registro = new ConcurrentHashMap<>();

    private static boolean vivo(Entrada e) {
        return System.currentTimeMillis() - e.ultimoLatido < Config.LATIDO_MS * 3;
    }

    public static void main(String[] args) throws Exception {
        ServidorBase s = new ServidorBase("descubrimiento", Config.PUERTO_REGISTRO, 4);

        // Un servicio se registra o renueva su latido
        s.ruta("POST", "/registro", p -> {
            Map<String, Object> b = p.cuerpo();
            String nombre = Json.texto(b, "nombre");
            String url = Json.texto(b, "url");
            Entrada anterior = registro.get(nombre);
            registro.put(nombre, new Entrada(url, System.currentTimeMillis()));
            if (anterior == null || !vivo(anterior)) {
                System.out.println("[descubrimiento] Servicio registrado: " + nombre + " -> " + url);
            }
            Map<String, Object> r = new LinkedHashMap<>();
            r.put("registrado", nombre);
            return r;
        });

        // Lista de servicios y su estado
        s.ruta("GET", "/servicios", p -> {
            List<Object> lista = new ArrayList<>();
            for (Map.Entry<String, Entrada> e : registro.entrySet()) {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("nombre", e.getKey());
                m.put("url", e.getValue().url);
                m.put("estado", vivo(e.getValue()) ? "UP" : "DOWN");
                m.put("ultimoLatidoHaceSegundos",
                        (System.currentTimeMillis() - e.getValue().ultimoLatido) / 1000);
                lista.add(m);
            }
            return lista;
        });

        // El gateway pregunta dónde está un servicio
        s.ruta("GET", "/servicios/{nombre}", p -> {
            String nombre = p.parametro("nombre");
            Entrada e = registro.get(nombre);
            if (e == null) {
                throw new ServidorBase.ErrorHttp(404, "El servicio '" + nombre + "' no está registrado.");
            }
            if (!vivo(e)) {
                throw new ServidorBase.ErrorHttp(503, "El servicio '" + nombre + "' no está disponible.");
            }
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("nombre", nombre);
            m.put("url", e.url);
            return m;
        });

        s.iniciar();
    }
}
