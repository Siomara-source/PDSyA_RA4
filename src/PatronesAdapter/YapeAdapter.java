package patronesadapter;

public class YapeAdapter implements IMedioPago {

    private final ServicioYape servicio; // el objeto adaptado

    public YapeAdapter(ServicioYape servicio) {
        this.servicio = servicio;
    }

    @Override
    public boolean procesarPago(double monto) {
        long centimos = Math.round(monto * 100);
        return "OK".equals(servicio.pagarEnCentimos(centimos));
    }
}
