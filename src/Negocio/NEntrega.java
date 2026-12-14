package Negocio;

import Datos.DEntrega;
import Util.ItemCombo;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/** Reglas de negocio de programación y resultado de entregas. */
public class NEntrega {

    private final DEntrega dEntrega = new DEntrega();

    public List<Object[]> listarPorProgramar() throws SQLException {
        return dEntrega.listarPedidosPorProgramar();
    }

    public ArrayList<ItemCombo> listarRepartidores() throws SQLException {
        return dEntrega.listarRepartidores();
    }

    public ArrayList<ItemCombo> listarVehiculos() throws SQLException {
        return dEntrega.listarVehiculos();
    }

    public List<Object[]> listarProgramadas(int idUsuario) throws SQLException {
        return dEntrega.listarEntregasProgramadas(idUsuario);
    }

    /** Regla: la hora acordada con el cliente debe ser futura. */
    public void programar(int idPedido, int idRepartidor, int idVehiculo, Date fechaHora)
            throws NegocioException, SQLException {
        if (idPedido <= 0) {
            throw new NegocioException("Seleccione un pedido de la tabla.");
        }
        if (idRepartidor <= 0) {
            throw new NegocioException("Seleccione el repartidor.");
        }
        if (idVehiculo <= 0) {
            throw new NegocioException("No hay vehículos disponibles.");
        }
        if (fechaHora == null || !fechaHora.after(new Date())) {
            throw new NegocioException("La hora acordada debe ser futura.");
        }
        dEntrega.programar(idPedido, idRepartidor, idVehiculo, new Timestamp(fechaHora.getTime()));
    }

    /** Regla: una entrega fallida exige motivo; la observación tiene máximo 200 caracteres. */
    public void registrarResultado(int idEntrega, boolean exitosa, String observacion, boolean clienteCancela)
            throws NegocioException, SQLException {
        if (idEntrega <= 0) {
            throw new NegocioException("Seleccione una entrega de la tabla.");
        }
        String obs = observacion == null ? "" : observacion.trim();
        if (!exitosa && obs.isEmpty()) {
            throw new NegocioException("Indique el motivo de la falla en Observación.");
        }
        if (obs.length() > 200) {
            throw new NegocioException("La observación no puede pasar de 200 caracteres.");
        }
        dEntrega.registrarResultado(idEntrega, exitosa, obs.isEmpty() ? null : obs, clienteCancela);
    }
}
