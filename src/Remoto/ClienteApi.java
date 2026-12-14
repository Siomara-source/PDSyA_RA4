package Remoto;

import Negocio.NegocioException;
import Util.Config;
import Util.Json;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;

/**
 * Cliente HTTP de la app de escritorio. Toda llamada pasa por el API Gateway:
 * http://localhost:8080/api/{servicio}/{ruta}
 */
public final class ClienteApi {

    private static final HttpClient HTTP = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(3)).build();

    private ClienteApi() {
    }

    public static Object get(String servicio, String ruta) throws NegocioException {
        return enviar(HttpRequest.newBuilder(URI.create(Config.URL_GATEWAY + "/" + servicio + ruta))
                .timeout(Duration.ofSeconds(15)).GET().build());
    }

    public static Object post(String servicio, String ruta, Object cuerpo) throws NegocioException {
        return enviar(HttpRequest.newBuilder(URI.create(Config.URL_GATEWAY + "/" + servicio + ruta))
                .timeout(Duration.ofSeconds(15))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(Json.stringify(cuerpo), StandardCharsets.UTF_8))
                .build());
    }

    private static Object enviar(HttpRequest peticion) throws NegocioException {
        HttpResponse<String> r;
        try {
            r = HTTP.send(peticion, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        } catch (IOException ex) {
            throw new ServicioNoDisponibleException("No se pudo conectar con el API Gateway (" + Config.URL_GATEWAY
                    + ").\nInicie los servicios (Descubrimiento, Pagos, Pedidos y Gateway) e intente de nuevo.");
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new ServicioNoDisponibleException("La operación fue interrumpida.");
        }
        int codigo = r.statusCode();
        if (codigo >= 200 && codigo < 300) {
            return Json.parse(r.body());
        }
        String mensaje;
        try {
            Object o = Json.parse(r.body());
            mensaje = String.valueOf(((Map<?, ?>) o).get("error"));
        } catch (RuntimeException ex) {
            mensaje = "El servicio respondió con el código " + codigo + ".";
        }
        if (codigo == 502 || codigo == 503) {
            throw new ServicioNoDisponibleException(mensaje);
        }
        throw new NegocioException(mensaje);
    }

    // ---- ayudas para leer el JSON de respuesta ----
    @SuppressWarnings("unchecked")
    static Map<String, Object> mapa(Object o) {
        return (Map<String, Object>) o;
    }

    static int entero(Map<String, Object> m, String k) {
        return Json.entero(m, k);
    }

    static double decimal(Map<String, Object> m, String k) {
        return Json.decimal(m, k);
    }

    static String texto(Map<String, Object> m, String k) {
        Object v = m.get(k);
        return v == null ? null : v.toString();
    }
}
