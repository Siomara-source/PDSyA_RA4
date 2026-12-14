package patronesfactory;

import Entidades.ECliente;
import patrones.singleton.GeneradorNumeracion;


public abstract class ComprobanteCreator {

    /** FACTORY METHOD: cada subclase decide qué clase concreta instanciar. */
    protected abstract Comprobante crearComprobante(ECliente cliente, String numero);

    /** Cada tipo de comprobante tiene su propia serie. */
    protected abstract String getSerie();

    /** Flujo común: pide el número al Singleton y fabrica el comprobante. */
    public Comprobante emitir(ECliente cliente) {
        String numero = GeneradorNumeracion.getInstancia().siguienteNumero(getSerie());
        return crearComprobante(cliente, numero);
    }
}
