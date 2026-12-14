package Negocio;

/**
 * Excepción de la capa de negocio. Se lanza cuando se incumple una regla
 * (dato vacío, stock insuficiente, monto inválido, etc.).
 * La capa de presentación solo muestra su mensaje al usuario.
 */
public class NegocioException extends Exception {

    public NegocioException(String mensaje) {
        super(mensaje);
    }
}
