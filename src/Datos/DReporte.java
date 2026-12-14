package Datos;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DReporte {

    public List<Object[]> ventasPorDia(java.sql.Date desde, java.sql.Date hasta) throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ReporteVentas(?,?)}")) {
            cs.setDate(1, desde);
            cs.setDate(2, hasta);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getDate("Fecha"), rs.getInt("Pedidos"), rs.getDouble("VentaAgua"),
                        rs.getDouble("Delivery"), rs.getDouble("Total")});
                }
            }
        }
        return filas;
    }

    public List<Object[]> productosVendidos(java.sql.Date desde, java.sql.Date hasta) throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ReporteProductosVendidos(?,?)}")) {
            cs.setDate(1, desde);
            cs.setDate(2, hasta);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getString("NombreProducto"), rs.getString("TipoAgua"),
                        rs.getLong("UnidadesVendidas"), rs.getDouble("MontoVendido")});
                }
            }
        }
        return filas;
    }
}
