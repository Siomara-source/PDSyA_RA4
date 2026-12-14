package patrones.singleton;

import java.util.HashMap;
import java.util.Map;

public final class GeneradorNumeracion {

    private static volatile GeneradorNumeracion instancia;
    private final Map<String, Integer> contadores = new HashMap<>();

    private GeneradorNumeracion() {
    }

    public static GeneradorNumeracion getInstancia() {
        if (instancia == null) {
            synchronized (GeneradorNumeracion.class) {
                if (instancia == null) {
                    instancia = new GeneradorNumeracion();
                }
            }
        }
        return instancia;
    }

    public synchronized String siguienteNumero(String serie) {
        int numero = contadores.merge(serie, 1, Integer::sum);
        return String.format("%06d", numero);
    }
}
