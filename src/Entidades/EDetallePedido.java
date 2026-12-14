package Entidades;

public class EDetallePedido {

    private final int idProducto;
    private final String nombreProducto;
    private final double precioUnitario;
    private int cantidad;

    public EDetallePedido(int idProducto, String nombreProducto, double precioUnitario, int cantidad) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return Math.round(precioUnitario * cantidad * 100.0) / 100.0;
    }
}
