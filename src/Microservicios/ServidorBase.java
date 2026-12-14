package Microservicios;

import Negocio.NegocioException;
import Util.Json;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Base común de los microservicios: enruta peticiones REST, convierte las
 * respuestas a JSON y traduce las excepciones a códigos HTTP.
 *
 * 200/201 correcto | 400 petición mal formada | 404 ruta inexistente
 * 405 método no permitido | 422 regla de negocio incumplida
 * 503 base de datos no disponible | 500 error interno
 */
public class ServidorBase {

    /** Un manejador recibe la petición y devuelve el objeto a convertir en JSON. */
    public interface Manejador {

        Object manejar(Peticion p) throws Exception;
    }

    /** Excepción para responder con un código HTTP concreto. */
    public static class ErrorHttp extends Exception {

        public final int codigo;

        public ErrorHttp(int codigo, String mensaje) {
            super(mensaje);
            this.codigo = codigo;
        }
    }

    /** Respuesta con código distinto de 200 (por ejemplo 201 Created). */
    public static class Respuesta {

        public final int codigo;
        public final Object cuerpo;

        public Respuesta(int codigo, Object cuerpo) {
            this.codigo = codigo;
            this.cuerpo = cuerpo;
        }
    }

    public static class Peticion {

        public final String metodo;
        public final String ruta;
        private final Map<String, String> parametrosRuta;
        private final Map<String, String> consulta;
        private final String cuerpoTexto;

        Peticion(String metodo, String ruta, Map<String, String> parametrosRuta,
                 Map<String, String> consulta, String cuerpoTexto) {
            this.metodo = metodo;
            this.ruta = ruta;
            this.parametrosRuta = parametrosRuta;
            this.consulta = consulta;
            this.cuerpoTexto = cuerpoTexto;
        }

        /** Parámetro de la ruta, por ejemplo {id} en /pedidos/{id}. */
        public int parametroEntero(String nombre) throws ErrorHttp {
            try {
                return Integer.parseInt(parametrosRuta.get(nombre));
            } catch (NumberFormatException ex) {
                throw new ErrorHttp(400, "El parámetro '" + nombre + "' debe ser un número entero.");
            }
        }

        public String parametro(String nombre) {
            return parametrosRuta.get(nombre);
        }

        /** Parámetro de consulta, por ejemplo ?documento=123. */
        public String consulta(String nombre) {
            return consulta.get(nombre);
        }

        public Map<String, Object> cuerpo() {
            return Json.objeto(cuerpoTexto);
        }
    }

    private static final class Ruta {

        final String metodo;
        final Pattern patron;
        final List<String> nombres;
        final Manejador manejador;

        Ruta(String metodo, Pattern patron, List<String> nombres, Manejador manejador) {
            this.metodo = metodo;
            this.patron = patron;
            this.nombres = nombres;
            this.manejador = manejador;
        }
    }

    private final String nombre;
    private final int puerto;
    private final HttpServer servidor;
    private final List<Ruta> rutas = new ArrayList<>();

    /**
     * @param hilos 1 para servicios que usan la conexión JDBC única (Singleton);
     *              más de 1 solo para servicios sin acceso a datos.
     */
    public ServidorBase(String nombre, int puerto, int hilos) throws IOException {
        this.nombre = nombre;
        this.puerto = puerto;
        this.servidor = HttpServer.create(new InetSocketAddress(puerto), 0);
        this.servidor.setExecutor(Executors.newFixedThreadPool(hilos));
        this.servidor.createContext("/", this::atender);

        Map<String, Object> salud = new LinkedHashMap<>();
        salud.put("estado", "UP");
        salud.put("servicio", nombre);
        ruta("GET", "/health", p -> salud);
    }

    /** Registra una ruta. La plantilla admite variables: /pedidos/{id}/pagos */
    public void ruta(String metodo, String plantilla, Manejador manejador) {
        List<String> nombres = new ArrayList<>();
        StringBuilder regex = new StringBuilder();
        Matcher m = Pattern.compile("\\{([a-zA-Z]+)\\}").matcher(plantilla);
        int ultimo = 0;
        while (m.find()) {
            regex.append(Pattern.quote(plantilla.substring(ultimo, m.start())));
            regex.append("([^/]+)");
            nombres.add(m.group(1));
            ultimo = m.end();
        }
        regex.append(Pattern.quote(plantilla.substring(ultimo)));
        rutas.add(new Ruta(metodo, Pattern.compile(regex.toString()), nombres, manejador));
    }

    public void iniciar() {
        servidor.start();
        System.out.println("[" + nombre + "] Servicio iniciado en http://localhost:" + puerto);
    }

    private void atender(HttpExchange ex) throws IOException {
        long t0 = System.currentTimeMillis();
        int codigo = 200;
        Object cuerpoRespuesta;
        String metodo = ex.getRequestMethod();
        String path = ex.getRequestURI().getPath();
        try {
            String cuerpoTexto = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);

            Ruta elegida = null;
            Matcher coincidencia = null;
            boolean existeRuta = false;
            for (Ruta r : rutas) {
                Matcher mm = r.patron.matcher(path);
                if (mm.matches()) {
                    existeRuta = true;
                    if (r.metodo.equalsIgnoreCase(metodo)) {
                        elegida = r;
                        coincidencia = mm;
                        break;
                    }
                }
            }
            if (elegida == null) {
                throw existeRuta ? new ErrorHttp(405, "Método no permitido: " + metodo)
                        : new ErrorHttp(404, "Ruta no encontrada: " + path);
            }
            Map<String, String> parametros = new LinkedHashMap<>();
            for (int k = 0; k < elegida.nombres.size(); k++) {
                parametros.put(elegida.nombres.get(k),
                        URLDecoder.decode(coincidencia.group(k + 1), StandardCharsets.UTF_8));
            }
            Object resultado = elegida.manejador.manejar(
                    new Peticion(metodo, path, parametros, parsearConsulta(ex.getRequestURI()), cuerpoTexto));
            if (resultado instanceof Respuesta) {
                codigo = ((Respuesta) resultado).codigo;
                cuerpoRespuesta = ((Respuesta) resultado).cuerpo;
            } else {
                cuerpoRespuesta = resultado;
            }
        } catch (ErrorHttp e) {
            codigo = e.codigo;
            cuerpoRespuesta = error(e.getMessage());
        } catch (NegocioException e) {
            codigo = 422;
            cuerpoRespuesta = error(e.getMessage());
        } catch (SQLException e) {
            if ("45000".equals(e.getSQLState())) {
                codigo = 422;                      // regla del procedimiento almacenado
                cuerpoRespuesta = error(e.getMessage());
            } else {
                codigo = 503;
                cuerpoRespuesta = error("No se pudo conectar con la base de datos. Revise que MySQL esté encendido en XAMPP.");
            }
        } catch (IllegalArgumentException e) {
            codigo = 400;
            cuerpoRespuesta = error(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            codigo = 500;
            cuerpoRespuesta = error("Error interno del servicio.");
        }

        byte[] bytes = Json.stringify(cuerpoRespuesta).getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        ex.sendResponseHeaders(codigo, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
        System.out.printf("[%s] %s %s -> %d (%d ms)%n", nombre, metodo, path, codigo,
                System.currentTimeMillis() - t0);
    }

    private static Map<String, Object> error(String mensaje) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("error", mensaje);
        return m;
    }

    private static Map<String, String> parsearConsulta(URI uri) {
        Map<String, String> m = new LinkedHashMap<>();
        String q = uri.getRawQuery();
        if (q == null || q.isEmpty()) {
            return m;
        }
        for (String par : q.split("&")) {
            int i = par.indexOf('=');
            String k = i < 0 ? par : par.substring(0, i);
            String v = i < 0 ? "" : par.substring(i + 1);
            m.put(URLDecoder.decode(k, StandardCharsets.UTF_8), URLDecoder.decode(v, StandardCharsets.UTF_8));
        }
        return m;
    }
}
