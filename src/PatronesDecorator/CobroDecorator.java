package patronesdecorator;

import java.util.Locale;

/**
 * DECORATOR base: tiene un Cobro dentro y lo envuelve.
 * Es un Cobro y a la vez TIENE un Cobro; eso permite apilarlos.
 */
public abstract class CobroDecorator implements Cobro {

    protected final Cobro envuelto;

    protected CobroDecorator(Cobro envuelto) {
        this.envuelto = envuelto;
    }

    protected double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    protected String linea(String concepto) {
        double aporte = calcularMonto() - envuelto.calcularMonto();
        return envuelto.descripcion() + "\n"
                + String.format(Locale.US, "   %-30s S/ %9.2f", concepto, aporte);
    }
}
