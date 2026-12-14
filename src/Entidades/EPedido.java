package Entidades;

import java.util.ArrayList;
import java.util.List;

public class EPedido {

    private int idCliente;
    private int idDireccion;
    private int idUsuario;
    private String modalidadPago;
    private int envasesPrestados;
    private final List<EDetallePedido> detalle = new ArrayList<>();

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(int idDireccion) {
        this.idDireccion = idDireccion;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getModalidadPago() {
        return modalidadPago;
    }

    public void setModalidadPago(String modalidadPago) {
        this.modalidadPago = modalidadPago;
    }

    public int getEnvasesPrestados() {
        return envasesPrestados;
    }

    public void setEnvasesPrestados(int envasesPrestados) {
        this.envasesPrestados = envasesPrestados;
    }

    public List<EDetallePedido> getDetalle() {
        return detalle;
    }

    public double getSubtotal() {
        double total = 0;
        for (EDetallePedido d : detalle) {
            total += d.getSubtotal();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public int getTotalUnidades() {
        int n = 0;
        for (EDetallePedido d : detalle) {
            n += d.getCantidad();
        }
        return n;
    }

    /** Formato que espera sp_RegistrarPedido: [{"IdProducto":1,"Cantidad":2}, ...] */
    public String detalleJson() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < detalle.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append("{\"IdProducto\":").append(detalle.get(i).getIdProducto())
              .append(",\"Cantidad\":").append(detalle.get(i).getCantidad()).append("}");
        }
        return sb.append("]").toString();
    }
}
