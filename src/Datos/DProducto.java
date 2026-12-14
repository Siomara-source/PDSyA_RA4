package Datos;

import Entidades.EProducto;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DProducto {

    /** sp_ListarProductos: todos los productos con su stock. */
    public ArrayList<EProducto> listarProductos() throws SQLException {
        ArrayList<EProducto> lista = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarProductos()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                EProducto p = new EProducto();
                p.setIdProducto(rs.getInt("IdProducto"));
                p.setNombreProducto(rs.getString("NombreProducto"));
                p.setTipoAgua(rs.getString("TipoAgua"));
                p.setCapacidadLitros(rs.getDouble("CapacidadLitros"));
                p.setPrecioVenta(rs.getDouble("PrecioVenta"));
                p.setStock(rs.getInt("Stock"));
                p.setEstado(rs.getString("Estado"));
                lista.add(p);
            }
        }
        return lista;
    }
}
