package Datos;

import Util.ItemCombo;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DContacto {

    public List<Object[]> listarTelefonos(int idCliente) throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarTelefonos(?)}")) {
            cs.setInt(1, idCliente);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getInt("IdTelefono"), rs.getString("Numero"), rs.getString("Etiqueta"),
                        rs.getInt("EsPrincipal") == 1 ? "Sí" : "No"});
                }
            }
        }
        return filas;
    }

    public String registrarTelefono(int idCliente, String numero, String etiqueta, boolean principal)
            throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_RegistrarTelefono(?,?,?,?,?)}")) {
            cs.setInt(1, idCliente);
            cs.setString(2, numero);
            cs.setString(3, etiqueta);
            cs.setInt(4, principal ? 1 : 0);
            cs.registerOutParameter(5, Types.VARCHAR);
            cs.execute();
            return cs.getString(5);
        }
    }

    public ArrayList<ItemCombo> listarZonas() throws SQLException {
        ArrayList<ItemCombo> lista = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarZonas()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new ItemCombo(rs.getInt("IdZona"),
                        rs.getString("NombreZona") + " (delivery S/ "
                        + String.format(Locale.US, "%.2f", rs.getDouble("TarifaDelivery")) + ")"));
            }
        }
        return lista;
    }

    public List<Object[]> listarDirecciones(int idCliente) throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarDirecciones(?)}")) {
            cs.setInt(1, idCliente);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getInt("IdDireccion"), rs.getString("Etiqueta"), rs.getString("NombreSedeArea"),
                        rs.getString("Direccion"), rs.getString("Referencia"), rs.getString("ContactoRecepcion"),
                        rs.getString("TelefonoContacto"), rs.getString("NombreZona")});
                }
            }
        }
        return filas;
    }

    public String registrarDireccion(int idCliente, int idZona, String etiqueta, String sede, String direccion,
                                     String referencia, String contacto, String telefonoContacto)
            throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_RegistrarDireccion(?,?,?,?,?,?,?,?,?)}")) {
            cs.setInt(1, idCliente);
            cs.setInt(2, idZona);
            cs.setString(3, etiqueta);
            cs.setString(4, sede);
            cs.setString(5, direccion);
            cs.setString(6, referencia);
            cs.setString(7, contacto);
            cs.setString(8, telefonoContacto);
            cs.registerOutParameter(9, Types.VARCHAR);
            cs.execute();
            return cs.getString(9);
        }
    }
}
