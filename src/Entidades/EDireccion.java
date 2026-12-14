package Entidades;

public class EDireccion {

    private int idDireccion;
    private String etiqueta;
    private String direccion;
    private String nombreZona;
    private double tarifaDelivery;

    public int getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(int idDireccion) {
        this.idDireccion = idDireccion;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public void setEtiqueta(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombreZona() {
        return nombreZona;
    }

    public void setNombreZona(String nombreZona) {
        this.nombreZona = nombreZona;
    }

    public double getTarifaDelivery() {
        return tarifaDelivery;
    }

    public void setTarifaDelivery(double tarifaDelivery) {
        this.tarifaDelivery = tarifaDelivery;
    }

    @Override
    public String toString() {
        return etiqueta + " - " + direccion + " (" + nombreZona + ", delivery S/ "
                + String.format(java.util.Locale.US, "%.2f", tarifaDelivery) + ")";
    }
}
