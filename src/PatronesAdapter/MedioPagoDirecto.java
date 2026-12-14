package patronesadapter;

public class MedioPagoDirecto implements IMedioPago {

    @Override
    public boolean procesarPago(double monto) {
        return monto > 0;
    }
}
