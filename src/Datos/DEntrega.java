package Datos;

import Util.ItemCombo;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class DEntrega {

    public List<Object[]> listarPedidosPorProgramar() throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        for (String estado : new String[]{"REGISTRADO", "REPROGRAMAR"}) {
            try (CallableStatement cs = cn.prepareCall("{call sp_ListarPedidos(?)}")) {
                cs.setString(1, estado);
                try (ResultSet rs = cs.executeQuery()) {
                    while (rs.next()) {
                        filas.add(new Object[]{
                            rs.getInt("IdPedido"), rs.getString("Cliente"), rs.getString("NombreZona"),
                            rs.getString("Direccion"), rs.getDouble("Total"), rs.getDouble("PagadoNeto"),
                            rs.getString("Estado")});
                    }
                }
            }
        }
        filas.sort((a, b) -> Integer.compare((Integer) a[0], (Integer) b[0]));
        return filas;
    }

    public ArrayList<ItemCombo> listarRepartidores() throws SQLException {
        ArrayList<ItemCombo> lista = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarRepartidores()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new ItemCombo(rs.getInt("IdRepartidor"), rs.getString("Nombre")));
            }
        }
        return lista;
    }

    public ArrayList<ItemCombo> listarVehiculos() throws SQLException {
        ArrayList<ItemCombo> lista = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarVehiculos()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                String texto = rs.getString("Placa") + " - " + rs.getString("TipoVehiculo")
                        + " (cap. " + rs.getInt("CapacidadBidones") + " bidones)";
                lista.add(new ItemCombo(rs.getInt("IdVehiculo"), texto));
            }
        }
        return lista;
    }

    public void programar(int idPedido, int idRepartidor, int idVehiculo, Timestamp fechaHora) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ProgramarEntrega(?,?,?,?)}")) {
            cs.setInt(1, idPedido);
            cs.setInt(2, idRepartidor);
            cs.setInt(3, idVehiculo);
            cs.setTimestamp(4, fechaHora);
            cs.execute();
        }
    }

    public List<Object[]> listarEntregasProgramadas(int idUsuario) throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarEntregasProgramadas(?)}")) {
            cs.setInt(1, idUsuario);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getInt("IdEntrega"), rs.getInt("IdPedido"), rs.getInt("NumeroIntento"),
                        rs.getTimestamp("FechaHoraAcordada"), rs.getString("Repartidor"), rs.getString("Placa"),
                        rs.getString("Cliente"), rs.getString("TelefonoCliente"), rs.getString("Direccion"),
                        rs.getString("Referencia"), rs.getString("ContactoRecepcion"), rs.getString("NombreZona")});
                }
            }
        }
        return filas;
    }

    public void registrarResultado(int idEntrega, boolean exitosa, String observacion, boolean clienteCancela)
            throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_RegistrarResultadoEntrega(?,?,?,?)}")) {
            cs.setInt(1, idEntrega);
            cs.setInt(2, exitosa ? 1 : 0);
            cs.setString(3, observacion);
            cs.setInt(4, clienteCancela ? 1 : 0);
            cs.execute();
        }
    }
}
