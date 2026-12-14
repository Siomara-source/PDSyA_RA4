package Datos;

import Entidades.ECliente;
import Util.ItemCombo;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

public class DCliente {

    public ArrayList<ECliente> listarClientes() throws SQLException {
        ArrayList<ECliente> clientes = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_listarClientes()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                ECliente cli = new ECliente();
                cli.setIdcliente(rs.getInt("idcliente"));
                cli.setIdTipoCliente(rs.getInt("idTipoCliente"));
                cli.setTipoCliente(rs.getString("TipoCliente"));
                cli.setNombre(rs.getString("Nombre"));
                cli.setTipoDocumento(rs.getString("TipoDocumento"));
                cli.setDocumento(rs.getString("Documento"));
                cli.setCorreo(rs.getString("Correo"));
                cli.setFecha(rs.getDate("FechaRegistro"));
                cli.setEstado(rs.getString("Estado"));
                clientes.add(cli);
            }
        }
        return clientes;
    }

    public ArrayList<ItemCombo> listarTiposCliente() throws SQLException {
        ArrayList<ItemCombo> tipos = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarTiposCliente()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                tipos.add(new ItemCombo(rs.getInt("IdTipoCliente"), rs.getString("NombreTipo")));
            }
        }
        return tipos;
    }

    public String registrar(ECliente c) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_RegistrarCliente(?,?,?,?,?,?)}")) {
            cs.setInt(1, c.getIdTipoCliente());
            cs.setString(2, c.getNombre());
            cs.setString(3, c.getTipoDocumento());
            cs.setString(4, c.getDocumento());
            cs.setString(5, c.getCorreo());
            cs.registerOutParameter(6, Types.VARCHAR);
            cs.execute();
            return cs.getString(6);
        }
    }

    public String actualizar(ECliente c) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ActualizarCliente(?,?,?,?,?,?,?)}")) {
            cs.setInt(1, c.getIdcliente());
            cs.setInt(2, c.getIdTipoCliente());
            cs.setString(3, c.getNombre());
            cs.setString(4, c.getTipoDocumento());
            cs.setString(5, c.getDocumento());
            cs.setString(6, c.getCorreo());
            cs.registerOutParameter(7, Types.VARCHAR);
            cs.execute();
            return cs.getString(7);
        }
    }

    public String eliminar(int idCliente) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_EliminarCliente(?,?)}")) {
            cs.setInt(1, idCliente);
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.execute();
            return cs.getString(2);
        }
    }
    
    public ECliente buscarPorDocumento(String tipoDocumento, String documento) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_BuscarClientePorDocumento(?,?)}")) {
            cs.setString(1, tipoDocumento);
            cs.setString(2, documento);
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    ECliente cli = new ECliente();
                    cli.setIdcliente(rs.getInt("idcliente"));
                    cli.setIdTipoCliente(rs.getInt("idTipoCliente"));
                    cli.setTipoCliente(rs.getString("TipoCliente"));
                    cli.setNombre(rs.getString("Nombre"));
                    cli.setTipoDocumento(rs.getString("TipoDocumento"));
                    cli.setDocumento(rs.getString("Documento"));
                    cli.setCorreo(rs.getString("Correo"));
                    cli.setFecha(rs.getDate("FechaRegistro"));
                    cli.setEstado(rs.getString("Estado"));
                    return cli;
                }
            }
        }
        return null;
    }
}