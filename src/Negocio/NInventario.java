package Negocio;

import Datos.DInventario;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Reglas de negocio de consulta de inventario. */
public class NInventario {

    private final DInventario dInventario = new DInventario();

    /** Regla: el filtro "stock bajo" muestra solo los productos con estado BAJO (columna 7). */
    public List<Object[]> listarStock(boolean soloStockBajo) throws SQLException {
        List<Object[]> todos = dInventario.listarStock();
        if (!soloStockBajo) {
            return todos;
        }
        List<Object[]> bajos = new ArrayList<>();
        for (Object[] f : todos) {
            if ("BAJO".equals(f[7])) {
                bajos.add(f);
            }
        }
        return bajos;
    }

    public int contarStockBajo() throws SQLException {
        return dInventario.contarStockBajo();
    }

    public List<Object[]> listarMovimientos(int idProducto) throws SQLException {
        return dInventario.listarMovimientos(idProducto);
    }
}
