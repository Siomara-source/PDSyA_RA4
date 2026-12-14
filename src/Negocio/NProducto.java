package Negocio;

import Datos.DProducto;
import Entidades.EProducto;
import java.sql.SQLException;
import java.util.ArrayList;

/** Reglas de negocio de productos. */
public class NProducto {

    private final DProducto dProducto = new DProducto();

    /** Regla: solo se pueden vender o comprar productos ACTIVOS. */
    public ArrayList<EProducto> listarActivos() throws SQLException {
        ArrayList<EProducto> activos = new ArrayList<>();
        for (EProducto p : dProducto.listarProductos()) {
            if ("ACTIVO".equals(p.getEstado())) {
                activos.add(p);
            }
        }
        return activos;
    }
}
