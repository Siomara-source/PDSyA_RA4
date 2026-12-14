package Datos;

import Entidades.EUsuario;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DUsuario {

    public EUsuario login(String nombreUsuario, String clave) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();
        EUsuario usuario = null;

        try (CallableStatement cs = cn.prepareCall("{call sp_Login(?,?)}")) {
            cs.setString(1, nombreUsuario);
            cs.setString(2, clave);
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    usuario = new EUsuario();
                    usuario.setIdUsuario(rs.getInt("IdUsuario"));
                    usuario.setNombreUsuario(rs.getString("NombreUsuario"));
                    usuario.setNombreCompleto(rs.getString("NombreCompleto"));
                    usuario.setIdRol(rs.getInt("IdRol"));
                    usuario.setNombreRol(rs.getString("NombreRol"));
                }
            }
        }

        if (usuario == null) {
            throw new SQLException("Usuario o contraseña incorrectos.");
        }

        cargarPermisos(cn, usuario);
        return usuario;
    }

    private void cargarPermisos(Connection cn, EUsuario usuario) throws SQLException {
        try (CallableStatement cs = cn.prepareCall("{call sp_ObtenerPermisos(?)}")) {
            cs.setInt(1, usuario.getIdUsuario());
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    usuario.agregarPermiso(rs.getString("NombrePermiso"));
                }
            }
        }
    }
}