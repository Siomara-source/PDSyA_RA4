package Datos;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DCancelacion {

    public List<Object[]> listarPedidosCancelables() throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        Connection cn = Conexion.getInstance().getConection();

        for (String estado : new String[]{"REGISTRADO", "PROGRAMADO", "REPROGRAMAR"}) {
            try (CallableStatement cs = cn.prepareCall("{call sp_ListarPedidos(?)}")) {
                cs.setString(1, estado);
                try (ResultSet rs = cs.executeQuery()) {
                    while (rs.next()) {
                        filas.add(new Object[]{
                            rs.getInt("IdPedido"), rs.getString("Cliente"), rs.getString("NombreZona"),
                            rs.getDouble("Total"), rs.getDouble("PagadoNeto"), rs.getDouble("CostoDelivery"),
                            rs.getString("Estado")});
                    }
                }
            }
        }
        filas.sort((a, b) -> Integer.compare((Integer) a[0], (Integer) b[0]));
        return filas;
    }

    
    public void cancelar(int idPedido, String motivo, boolean retenerDelivery) throws SQLException {
        Connection cn = Conexion.getInstance().getConection();

        try (CallableStatement cs = cn.prepareCall("{call sp_CancelarPedido(?,?,?)}")) {
            cs.setInt(1, idPedido);
            cs.setString(2, motivo);
            cs.setInt(3, retenerDelivery ? 1 : 0);
            cs.execute();
        }
    }
}
