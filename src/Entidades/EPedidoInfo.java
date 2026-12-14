package Entidades;

public class EPedidoInfo {

    private int idPedido;
    private int idCliente;
    private String cliente;
    private String tipoCliente;
    private String estado;
    private String modalidadPago;
    private double total;
    private double adelantoRequerido;
    private double pagadoNeto;
    private double saldo;

    public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String tipoCliente) { this.tipoCliente = tipoCliente; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getModalidadPago() { return modalidadPago; }
    public void setModalidadPago(String modalidadPago) { this.modalidadPago = modalidadPago; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public double getAdelantoRequerido() { return adelantoRequerido; }
    public void setAdelantoRequerido(double adelantoRequerido) { this.adelantoRequerido = adelantoRequerido; }

    public double getPagadoNeto() { return pagadoNeto; }
    public void setPagadoNeto(double pagadoNeto) { this.pagadoNeto = pagadoNeto; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
}
