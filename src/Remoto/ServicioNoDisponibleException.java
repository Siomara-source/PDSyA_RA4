package Remoto;

import Negocio.NegocioException;

/** El API Gateway o el microservicio no respondió (apagado, sin red o sin base de datos). */
public class ServicioNoDisponibleException extends NegocioException {

    public ServicioNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
