package patronesdecorator;

public class ConGarantiaEnvase extends CobroDecorator {

    private final int bidonesNuevos;
    private final double montoPorBidon;

    public ConGarantiaEnvase(Cobro envuelto, int bidonesNuevos, double montoPorBidon) {
        super(envuelto);
        this.bidonesNuevos = bidonesNuevos;
        this.montoPorBidon = montoPorBidon;
    }

    @Override
    public double calcularMonto() {
        return redondear(envuelto.calcularMonto() + bidonesNuevos * montoPorBidon);
    }

    @Override
    public String descripcion() {
        return linea("Garantia envase (" + bidonesNuevos + " x S/ " + (int) montoPorBidon + ")");
    }
}
