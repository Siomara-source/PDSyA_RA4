package Microservicios;

import Util.Config;
import Util.Json;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executors;

/**
 * API GATEWAY (puerto 8080): punto de entrada único.
 * Recibe  /api/{servicio}/{ruta}  , pregunta a Service Discovery dónde está
 * ese servicio y reenvía la petición tal cual.
 *
 *   /api/pagos/...      -> microservicio de Pagos
 *   /api/pedidos/...    -> microservicio de Pedidos
 *   /api/servicios      -> estado de todos los servicios registrados
 *   /health             -> estado del propio gateway
 */
public class ApiGateway {

    private static final HttpClient HTTP = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(3)).build();

    public static void main(String[] args) throws Exception {
        HttpServer servidor = HttpServer.create(new InetSocketAddress(Config.PUERTO_GATEWAY), 0);
        servidor.setExecutor(Executors.newCachedThreadPool());
        servidor.createContext("/", ApiGateway::atender);
        servidor.start();
        System.out.println("[gateway] API Gateway iniciado en http://localhost:" + Config.PUERTO_GATEWAY + "/api");
    }

    private static void atender(HttpExchange ex) throws IOException {
        long t0 = System.currentTimeMillis();
        String metodo = ex.getRequestMethod();
        String path = ex.getRequestURI().getPath();
        String consulta = ex.getRequestURI().getRawQuery();
        int codigo;
        String tipo = "application/json; charset=UTF-8";
        byte[] cuerpo;
        try {
            byte[] entrada = ex.getRequestBody().readAllBytes();
            String destino;
            String servicio = "-";

            if (path.equals("/health")) {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("estado", "UP");
                m.put("servicio", "gateway");
                respuestaPropia(ex, 200, Json.stringify(m), metodo, path, t0, servicio);
                return;
            } else if (path.equals("/api/servicios")) {
                destino = Config.URL_REGISTRO + "/servicios";
                servicio = "descubrimiento";
            } else if (path.startsWith("/api/") && path.length() > 5) {
                String resto = path.substring(5);
                int i = resto.indexOf('/');
                servicio = i < 0 ? resto : resto.substring(0, i);
                String rutaServicio = i < 0 ? "/" : resto.substring(i);

                // Service Discovery: ¿dónde está este servicio?
                HttpResponse<String> r = HTTP.send(
                        HttpRequest.newBuilder(URI.create(Config.URL_REGISTRO + "/servicios/" + servicio))
                                .timeout(Duration.ofSeconds(3)).GET().build(),
                        HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
                if (r.statusCode() != 200) {
                    respuestaPropia(ex, r.statusCode(), r.body(), metodo, path, t0, servicio);
                    return;
                }
                destino = Json.texto(Json.objeto(r.body()), "url") + rutaServicio;
            } else {
                respuestaPropia(ex, 404, "{\"error\":\"Ruta no encontrada. Use /api/{servicio}/...\"}", metodo, path, t0, "-");
                return;
            }
            if (consulta != null) {
                destino += "?" + consulta;
            }

            HttpRequest.Builder peticion = HttpRequest.newBuilder(URI.create(destino))
                    .timeout(Duration.ofSeconds(15))
                    .method(metodo, entrada.length == 0
                            ? HttpRequest.BodyPublishers.noBody()
                            : HttpRequest.BodyPublishers.ofByteArray(entrada));
            String contentType = ex.getRequestHeaders().getFirst("Content-Type");
            if (contentType != null) {
                peticion.header("Content-Type", contentType);
            }
            HttpResponse<byte[]> resp = HTTP.send(peticion.build(), HttpResponse.BodyHandlers.ofByteArray());
            codigo = resp.statusCode();
            cuerpo = resp.body();
            System.out.printf("[gateway] %s %s -> %s (%d) %d ms%n", metodo, path, destino, codigo,
                    System.currentTimeMillis() - t0);
        } catch (IOException e) {
            codigo = 502;
            cuerpo = "{\"error\":\"El servicio no responde. Verifique que esté iniciado.\"}".getBytes(StandardCharsets.UTF_8);
            System.out.println("[gateway] " + metodo + " " + path + " -> 502 (" + e.getClass().getSimpleName() + ")");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            codigo = 500;
            cuerpo = "{\"error\":\"Petición interrumpida.\"}".getBytes(StandardCharsets.UTF_8);
        } catch (RuntimeException e) {
            codigo = 400;
            cuerpo = "{\"error\":\"Petición inválida.\"}".getBytes(StandardCharsets.UTF_8);
        }
        enviar(ex, codigo, tipo, cuerpo);
    }

    private static void respuestaPropia(HttpExchange ex, int codigo, String json, String metodo,
                                        String path, long t0, String servicio) throws IOException {
        System.out.printf("[gateway] %s %s -> %d (%s) %d ms%n", metodo, path, codigo, servicio,
                System.currentTimeMillis() - t0);
        enviar(ex, codigo, "application/json; charset=UTF-8", json.getBytes(StandardCharsets.UTF_8));
    }

    private static void enviar(HttpExchange ex, int codigo, String tipo, byte[] cuerpo) throws IOException {
        ex.getResponseHeaders().set("Content-Type", tipo);
        ex.sendResponseHeaders(codigo, cuerpo.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(cuerpo);
        }
    }
}
