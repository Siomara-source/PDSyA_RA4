package Datos;

import Entidades.EPedidoInfo;
import Util.ItemCombo;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DPago {

    public EPedidoInfo consultarPedido(int idPedido) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();
        EPedidoInfo info = null;

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarPedidos(?)}")) {
            cs.setString(1, null); // null = todos los estados
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    if (rs.getInt("IdPedido") == idPedido) {
                        info = new EPedidoInfo();
                        info.setIdPedido(idPedido);
                        info.setIdCliente(rs.getInt("IdCliente"));
                        info.setCliente(rs.getString("Cliente"));
                        info.setTipoCliente(rs.getString("TipoCliente"));
                        break;
                    }
                }
            }
        }
        if (info == null) {
            return null;
        }

        try (CallableStatement cs = cn.prepareCall("{call sp_SaldoPedido(?)}")) {
            cs.setInt(1, idPedido);
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    info.setEstado(rs.getString("Estado"));
                    info.setModalidadPago(rs.getString("ModalidadPago"));
                    info.setTotal(rs.getDouble("Total"));
                    info.setAdelantoRequerido(rs.getDouble("AdelantoRequerido"));
                    info.setPagadoNeto(rs.getDouble("PagadoNeto"));
                    info.setSaldo(rs.getDouble("Saldo"));
                }
            }
        }
        return info;
    }

    public ArrayList<ItemCombo> listarMediosPago() throws SQLException {
        ArrayList<ItemCombo> lista = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarMediosPago()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new ItemCombo(rs.getInt("IdMedioPago"), rs.getString("NombreMedio")));
            }
        }
        return lista;
    }

    public List<Object[]> listarPagos(int idPedido) throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarPagosPedido(?)}")) {
            cs.setInt(1, idPedido);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getInt("IdPago"), rs.getString("NombreMedio"), rs.getString("TipoPago"),
                        rs.getString("Momento"), rs.getDouble("Monto"), rs.getTimestamp("FechaPago")});
                }
            }
        }
        return filas;
    }

    public void registrarPago(int idPedido, int idMedioPago, double monto, String momento) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_RegistrarPago(?,?,?,?)}")) {
            cs.setInt(1, idPedido);
            cs.setInt(2, idMedioPago);
            cs.setDouble(3, monto);
            cs.setString(4, momento);
            cs.execute();
        }
    }
}
