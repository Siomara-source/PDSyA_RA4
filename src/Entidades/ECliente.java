
package Entidades;

import java.util.Date;


public class ECliente {
    private int idcliente;
    private String correo;
    private String documento;
    private String estado;
    private Date Fecha;
    private int idTipoCliente;
    private String nombre;
    private String tipoDocumento;
     private String tipoCliente;

    public int getIdcliente() {
        return idcliente;
    }

    public void setIdcliente(int idcliente) {
        this.idcliente = idcliente;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFecha() {
        return Fecha;
    }

    public void setFecha(Date Fecha) {
        this.Fecha = Fecha;
    }

    public int getIdTipoCliente() {
        return idTipoCliente;
    }

    public void setIdTipoCliente(int idTipoCliente) {
        this.idTipoCliente = idTipoCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
    
    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public ECliente() {
    }

    public ECliente(int idcliente, String correo, String documento, String estado, Date Fecha, int idTipoCliente, String nombre, String tipoDocumento) {
        this.idcliente = idcliente;
        this.correo = correo;
        this.documento = documento;
        this.estado = estado;
        this.Fecha = Fecha;
        this.idTipoCliente = idTipoCliente;
        this.nombre = nombre;
        this.tipoDocumento = tipoDocumento;
    }
    
    
    
    
}
