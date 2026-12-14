package Util;

public final class Config {

    private Config() {
    }

    public static final int PUERTO_REGISTRO = 8761;   // Service Discovery
    public static final int PUERTO_GATEWAY = 8080;    // API Gateway (única entrada para la app)
    public static final int PUERTO_PAGOS = 8081;      // Microservicio de Pagos y Comprobantes
    public static final int PUERTO_PEDIDOS = 8082;    // Microservicio de Pedidos e Inventario

    public static final String URL_REGISTRO = "http://localhost:" + PUERTO_REGISTRO;
    public static final String URL_GATEWAY = "http://localhost:" + PUERTO_GATEWAY + "/api";

    public static final long LATIDO_MS = 5000;
}
