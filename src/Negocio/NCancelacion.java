package Negocio;

import Datos.DCancelacion;
import java.sql.SQLException;
import java.util.List;

/** Reglas de negocio de cancelación de pedidos. */
public class NCancelacion {

    private final DCancelacion dCancelacion = new DCancelacion();

    public List<Object[]> listarCancelables() throws SQLException {
        return dCancelacion.listarPedidosCancelables();
    }

    /** Regla: se reembolsa lo pagado, descontando el delivery si se decide retenerlo. */
    public double calcularReembolso(double pagado, double delivery, boolean retenerDelivery) {
        return Math.max(pagado - (retenerDelivery ? delivery : 0), 0);
    }

    public void cancelar(int idPedido, String motivo, boolean retenerDelivery)
            throws NegocioException, SQLException {
        if (idPedido <= 0) {
            throw new NegocioException("Seleccione un pedido de la tabla.");
        }
        motivo = motivo == null ? "" : motivo.trim();
        if (motivo.isEmpty()) {
            throw new NegocioException("Escriba el motivo de la cancelación.");
        }
        if (motivo.length() > 200) {
            throw new NegocioException("El motivo no puede pasar de 200 caracteres.");
        }
        dCancelacion.cancelar(idPedido, motivo, retenerDelivery);
    }
}
