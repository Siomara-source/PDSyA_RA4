package patronesfactory;

import java.util.Locale;

public class Comprobante {

    private final String tipo;
    private final String serie;
    private final String numero;
    private final String etiquetaDocumento; 
    private final String documento;
    private final String nombreCliente;

    public Comprobante(String tipo, String serie, String numero,
                       String etiquetaDocumento, String documento, String nombreCliente) {
        this.tipo = tipo;
        this.serie = serie;
        this.numero = numero;
        this.etiquetaDocumento = etiquetaDocumento;
        this.documento = documento;
        this.nombreCliente = nombreCliente;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNumeroCompleto() {
        return serie + "-" + numero;
    }

    public String texto(int idPedido, double total) {
        return tipo + " " + getNumeroCompleto()
                + "\n----------------------------------"
                + "\nCliente: " + nombreCliente
                + "\n" + etiquetaDocumento + ": " + documento
                + "\nPedido N° " + idPedido
                + String.format(Locale.US, "\nTotal pagado: S/ %.2f", total);
    }
}
