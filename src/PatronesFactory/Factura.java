package patronesfactory;

public class Factura extends Comprobante {

    public Factura(String serie, String numero, String ruc, String razonSocial) {
        super("FACTURA", serie, numero, "RUC", ruc, razonSocial);
    }
}
