package Datos;

import Util.ItemCombo;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class DGestionUsuario {

    public ArrayList<ItemCombo> listarRoles() throws SQLException {
        ArrayList<ItemCombo> lista = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarRoles()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new ItemCombo(rs.getInt("IdRol"), rs.getString("NombreRol")));
            }
        }
        return lista;
    }

    public List<Object[]> listarUsuarios() throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarUsuarios()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                filas.add(new Object[]{
                    rs.getInt("IdUsuario"), rs.getString("NombreUsuario"), rs.getString("NombreCompleto"),
                    rs.getString("Telefono"), rs.getString("NombreRol"), rs.getString("Estado"),
                    rs.getInt("IdRol")});
            }
        }
        return filas;
    }

    public String registrar(String usuario, String clave, String nombreCompleto, String telefono, int idRol)
            throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_RegistrarUsuario(?,?,?,?,?,?)}")) {
            cs.setString(1, usuario);
            cs.setString(2, clave);
            cs.setString(3, nombreCompleto);
            cs.setString(4, telefono);
            cs.setInt(5, idRol);
            cs.registerOutParameter(6, Types.VARCHAR);
            cs.execute();
            return cs.getString(6);
        }
    }

    public String actualizar(int idUsuario, String nombreCompleto, String telefono, int idRol) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ActualizarUsuario(?,?,?,?,?)}")) {
            cs.setInt(1, idUsuario);
            cs.setString(2, nombreCompleto);
            cs.setString(3, telefono);
            cs.setInt(4, idRol);
            cs.registerOutParameter(5, Types.VARCHAR);
            cs.execute();
            return cs.getString(5);
        }
    }

    public String cambiarEstado(int idUsuario, String estado) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_CambiarEstadoUsuario(?,?,?)}")) {
            cs.setInt(1, idUsuario);
            cs.setString(2, estado);
            cs.registerOutParameter(3, Types.VARCHAR);
            cs.execute();
            return cs.getString(3);
        }
    }

    public String cambiarClave(int idUsuario, String claveNueva) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_CambiarClave(?,?,?)}")) {
            cs.setInt(1, idUsuario);
            cs.setString(2, claveNueva);
            cs.registerOutParameter(3, Types.VARCHAR);
            cs.execute();
            return cs.getString(3);
        }
    }
}
