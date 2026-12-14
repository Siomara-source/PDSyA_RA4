package Negocio;

import Datos.DReporte;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

/** Reglas de negocio de reportes. */
public class NReporte {

    private final DReporte dReporte = new DReporte();

    private void validarRango(Date desde, Date hasta) throws NegocioException {
        if (desde == null || hasta == null) {
            throw new NegocioException("Indique la fecha inicial y la final.");
        }
        if (desde.toLocalDate().isAfter(hasta.toLocalDate())) {
            throw new NegocioException("La fecha inicial no puede ser mayor que la final.");
        }
    }

    public List<Object[]> ventasPorDia(Date desde, Date hasta) throws NegocioException, SQLException {
        validarRango(desde, hasta);
        return dReporte.ventasPorDia(desde, hasta);
    }

    public List<Object[]> productosVendidos(Date desde, Date hasta) throws NegocioException, SQLException {
        validarRango(desde, hasta);
        return dReporte.productosVendidos(desde, hasta);
    }
}
