package patronesdecorator;

import java.util.Locale;

public class CobroBase implements Cobro {

    private final double subtotal;

    public CobroBase(double subtotal) {
        this.subtotal = subtotal;
    }

    @Override
    public double calcularMonto() {
        return subtotal;
    }

    @Override
    public String descripcion() {
        return String.format(Locale.US, "   %-30s S/ %9.2f", "Subtotal agua", subtotal);
    }
}
