package patronesfactory;

import Entidades.ECliente;

public class BoletaCreator extends ComprobanteCreator {

    @Override
    protected String getSerie() {
        return "B001";
    }

    @Override
    protected Comprobante crearComprobante(ECliente cliente, String numero) {
        if (!"Natural".equalsIgnoreCase(cliente.getTipoCliente())) {
            throw new IllegalArgumentException("La boleta es solo para clientes naturales");
        }
        return new Boleta(getSerie(), numero, cliente.getDocumento(), cliente.getNombre());
    }
}
