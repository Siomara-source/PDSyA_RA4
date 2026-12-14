package Microservicios;

import Util.Config;
import Util.Json;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Registro {

    private Registro() {
    }

    public static void anunciar(String nombre, String urlPropia) {
        Thread hilo = new Thread(() -> {
            HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).build();
            Map<String, Object> cuerpo = new LinkedHashMap<>();
            cuerpo.put("nombre", nombre);
            cuerpo.put("url", urlPropia);
            String json = Json.stringify(cuerpo);
            boolean registrado = false;
            while (true) {
                try {
                    HttpRequest req = HttpRequest.newBuilder(URI.create(Config.URL_REGISTRO + "/registro"))
                            .timeout(Duration.ofSeconds(3))
                            .header("Content-Type", "application/json")
                            .POST(HttpRequest.BodyPublishers.ofString(json))
                            .build();
                    HttpResponse<String> r = http.send(req, HttpResponse.BodyHandlers.ofString());
                    if (r.statusCode() == 200 && !registrado) {
                        registrado = true;
                        System.out.println("[" + nombre + "] Registrado en Service Discovery (" + Config.URL_REGISTRO + ")");
                    }
                } catch (Exception ex) {
                    if (registrado || !mensajeMostrado) {
                        System.out.println("[" + nombre + "] Service Discovery no disponible, reintentando...");
                        mensajeMostrado = true;
                    }
                    registrado = false;
                }
                try {
                    Thread.sleep(Config.LATIDO_MS);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }, "latido-" + nombre);
        hilo.setDaemon(true);
        hilo.start();
    }

    private static volatile boolean mensajeMostrado = false;
}
