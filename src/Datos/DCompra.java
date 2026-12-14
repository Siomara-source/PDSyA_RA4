package Datos;

import Util.ItemCombo;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class DCompra {

    public ArrayList<ItemCombo> listarProveedoresActivos() throws SQLException {
        ArrayList<ItemCombo> lista = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarProveedores()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                if ("ACTIVO".equals(rs.getString("Estado"))) {
                    lista.add(new ItemCombo(rs.getInt("IdProveedor"),
                            rs.getString("RazonSocial") + " (RUC " + rs.getString("RUC") + ")"));
                }
            }
        }
        return lista;
    }

    public int registrar(int idProveedor, int idUsuario, String detalleJson) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_RegistrarCompra(?,?,?,?)}")) {
            cs.setInt(1, idProveedor);
            cs.setInt(2, idUsuario);
            cs.setString(3, detalleJson);
            cs.registerOutParameter(4, Types.INTEGER);
            cs.execute();
            return cs.getInt(4);
        }
    }

    public List<Object[]> listarCompras() throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarCompras()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                filas.add(new Object[]{
                    rs.getInt("IdCompra"), rs.getTimestamp("FechaCompra"), rs.getString("Proveedor"),
                    rs.getString("Registrado_Por"), rs.getDouble("Total")});
            }
        }
        return filas;
    }

    public List<Object[]> detalleCompra(int idCompra) throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_DetalleCompra(?)}")) {
            cs.setInt(1, idCompra);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getString("NombreProducto"), rs.getInt("Cantidad"),
                        rs.getDouble("PrecioUnitario"), rs.getDouble("Subtotal")});
                }
            }
        }
        return filas;
    }
}
