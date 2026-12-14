package patronesfactory;

public class Boleta extends Comprobante {

    public Boleta(String serie, String numero, String dni, String nombre) {
        super("BOLETA", serie, numero, "DNI", dni, nombre);
    }
}
