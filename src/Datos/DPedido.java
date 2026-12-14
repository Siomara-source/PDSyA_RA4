package Datos;

import Entidades.EDireccion;
import Entidades.EPedido;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

public class DPedido {

    /** sp_ListarDirecciones: direcciones activas de un cliente (con zona y tarifa). */
    public ArrayList<EDireccion> listarDirecciones(int idCliente) throws SQLException {
        ArrayList<EDireccion> lista = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ListarDirecciones(?)}")) {
            cs.setInt(1, idCliente);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    EDireccion d = new EDireccion();
                    d.setIdDireccion(rs.getInt("IdDireccion"));
                    d.setEtiqueta(rs.getString("Etiqueta"));
                    d.setDireccion(rs.getString("Direccion"));
                    d.setNombreZona(rs.getString("NombreZona"));
                    d.setTarifaDelivery(rs.getDouble("TarifaDelivery"));
                    lista.add(d);
                }
            }
        }
        return lista;
    }

    /** sp_ObtenerParametro: por ejemplo GARANTIA_ENVASE. */
    public double obtenerParametro(String clave) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_ObtenerParametro(?,?)}")) {
            cs.setString(1, clave);
            cs.registerOutParameter(2, Types.DECIMAL);
            cs.execute();
            return cs.getDouble(2);
        }
    }

    /**
     * sp_RegistrarPedido: guarda el pedido (con su detalle en JSON), descuenta stock, etc.
     * Si algo falla (stock insuficiente, cliente inactivo...) lanza SQLException con el mensaje.
     * Devuelve el número del pedido creado.
     */
    public int registrar(EPedido p) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_RegistrarPedido(?,?,?,?,?,?,?)}")) {
            cs.setInt(1, p.getIdCliente());
            cs.setInt(2, p.getIdDireccion());
            cs.setInt(3, p.getIdUsuario());
            cs.setString(4, p.getModalidadPago());
            cs.setInt(5, p.getEnvasesPrestados());
            cs.setString(6, p.detalleJson());
            cs.registerOutParameter(7, Types.INTEGER);
            cs.execute();
            return cs.getInt(7);
        }
    }

    /** sp_SaldoPedido: devuelve {Total, AdelantoRequerido} tal como quedaron en la base. */
    public double[] totalYAdelanto(int idPedido) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_SaldoPedido(?)}")) {
            cs.setInt(1, idPedido);
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    return new double[]{rs.getDouble("Total"), rs.getDouble("AdelantoRequerido")};
                }
            }
        }
        return new double[]{0, 0};
    }
}
