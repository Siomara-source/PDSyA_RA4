package patronesdecorator;

public class ConRecargoDelivery extends CobroDecorator {

    private final double recargo;

    public ConRecargoDelivery(Cobro envuelto, double recargo) {
        super(envuelto);
        this.recargo = recargo;
    }

    @Override
    public double calcularMonto() {
        return redondear(envuelto.calcularMonto() + recargo);
    }

    @Override
    public String descripcion() {
        return linea("Recargo delivery");
    }
}
