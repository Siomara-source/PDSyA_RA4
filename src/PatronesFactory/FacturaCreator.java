package patronesfactory;

import Entidades.ECliente;

public class FacturaCreator extends ComprobanteCreator {

    @Override
    protected String getSerie() {
        return "F001";
    }

    @Override
    protected Comprobante crearComprobante(ECliente cliente, String numero) {
        if (!"Empresa".equalsIgnoreCase(cliente.getTipoCliente())) {
            throw new IllegalArgumentException("La factura es solo para clientes empresa");
        }
        return new Factura(getSerie(), numero, cliente.getDocumento(), cliente.getNombre());
    }
}
