package Datos;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DInventario {

    public List<Object[]> listarStock() throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarProductos()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                int stock = rs.getInt("Stock");
                int minimo = rs.getInt("StockMinimo");
                filas.add(new Object[]{
                    rs.getInt("IdProducto"), rs.getString("NombreProducto"), rs.getString("TipoAgua"),
                    rs.getDouble("CapacidadLitros"), rs.getDouble("PrecioVenta"), stock, minimo,
                    stock <= minimo ? "BAJO" : "OK"});
            }
        }
        return filas;
    }

    public int contarStockBajo() throws SQLException {
        int n = 0;
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarStockBajo()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                n++;
            }
        }
        return n;
    }

    public List<Object[]> listarMovimientos(int idProducto) throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarMovimientosInventario(?)}")) {
            cs.setInt(1, idProducto);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getTimestamp("FechaMovimiento"), rs.getString("NombreProducto"),
                        rs.getString("NombreMovimiento"), rs.getString("Signo"), rs.getInt("Cantidad"),
                        rs.getObject("IdPedido"), rs.getObject("IdCompra"), rs.getString("Observacion")});
                }
            }
        }
        return filas;
    }
}
