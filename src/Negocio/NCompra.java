package Negocio;

import Datos.DCompra;
import Entidades.EProducto;
import Util.ItemCombo;
import Util.Sesion;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Reglas de negocio de compras a proveedores (aumentan el stock). */
public class NCompra {

    /** Línea del borrador de compra. */
    public static class Linea {
        public final int idProducto;
        public final String nombre;
        public final int cantidad;
        public final double precio;

        public Linea(int idProducto, String nombre, int cantidad, double precio) {
            this.idProducto = idProducto;
            this.nombre = nombre;
            this.cantidad = cantidad;
            this.precio = precio;
        }

        public double subtotal() {
            return Math.round(cantidad * precio * 100.0) / 100.0;
        }
    }

    private final DCompra dCompra = new DCompra();
    private final List<Linea> lineas = new ArrayList<>();

    public ArrayList<ItemCombo> listarProveedores() throws SQLException {
        return dCompra.listarProveedoresActivos();
    }

    public List<Object[]> listarCompras() throws SQLException {
        return dCompra.listarCompras();
    }

    public List<Object[]> detalleCompra(int idCompra) throws SQLException {
        return dCompra.detalleCompra(idCompra);
    }

    // ---------- Borrador ----------
    public void agregarLinea(EProducto p, int cantidad, double precio) throws NegocioException {
        if (p == null) {
            throw new NegocioException("Seleccione un producto.");
        }
        precio = Math.round(precio * 100.0) / 100.0;
        if (precio <= 0) {
            throw new NegocioException("El precio debe ser mayor a cero.");
        }
        if (cantidad <= 0) {
            throw new NegocioException("La cantidad debe ser mayor a cero.");
        }
        for (Linea l : lineas) {
            if (l.idProducto == p.getIdProducto()) {
                throw new NegocioException("Ese producto ya está en la lista. Quítelo si quiere cambiar la cantidad o el precio.");
            }
        }
        lineas.add(new Linea(p.getIdProducto(), p.getNombreProducto(), cantidad, precio));
    }

    public void quitarLinea(int posicion) throws NegocioException {
        if (posicion < 0 || posicion >= lineas.size()) {
            throw new NegocioException("Seleccione una línea de la tabla para quitarla.");
        }
        lineas.remove(posicion);
    }

    public List<Linea> getLineas() {
        return lineas;
    }

    public double getTotal() {
        double total = 0;
        for (Linea l : lineas) {
            total += l.subtotal();
        }
        return total;
    }

    public void limpiar() {
        lineas.clear();
    }

    // ---------- Registro ----------
    public int registrar(int idProveedor) throws NegocioException, SQLException {
        if (idProveedor <= 0) {
            throw new NegocioException("Seleccione el proveedor.");
        }
        if (lineas.isEmpty()) {
            throw new NegocioException("Agregue al menos un producto a la compra.");
        }
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < lineas.size(); i++) {
            Linea l = lineas.get(i);
            if (i > 0) {
                json.append(",");
            }
            json.append(String.format(Locale.US,
                    "{\"IdProducto\":%d,\"Cantidad\":%d,\"PrecioUnitario\":%.2f}",
                    l.idProducto, l.cantidad, l.precio));
        }
        json.append("]");
        return dCompra.registrar(idProveedor, Sesion.getInstance().getUsuario().getIdUsuario(), json.toString());
    }
}
