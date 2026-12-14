package Negocio;

import Datos.DCliente;
import Entidades.ECliente;
import Util.ItemCombo;
import Util.Sesion;
import java.sql.SQLException;
import java.util.ArrayList;

/** Reglas de negocio de clientes. */
public class NCliente {

    private static final String REGEX_CORREO = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";
    private final DCliente dCliente = new DCliente();

    public ArrayList<ECliente> listar() throws SQLException {
        return dCliente.listarClientes();
    }

    public ArrayList<ItemCombo> listarTipos() throws SQLException {
        return dCliente.listarTiposCliente();
    }

    /** Valida y arma la entidad. idCliente = 0 si es un registro nuevo. */
    public ECliente armar(int idCliente, int idTipoCliente, String nombre, String tipoDoc,
                          String documento, String correo) throws NegocioException {
        nombre = nombre == null ? "" : nombre.trim();
        documento = documento == null ? "" : documento.trim();
        correo = correo == null ? "" : correo.trim();

        if (idTipoCliente <= 0) {
            throw new NegocioException("Seleccione el tipo de cliente.");
        }
        if (nombre.isEmpty()) {
            throw new NegocioException("Ingrese el nombre del cliente.");
        }
        if (documento.isEmpty()) {
            throw new NegocioException("Ingrese el número de documento.");
        }
        if (!correo.isEmpty() && !correo.matches(REGEX_CORREO)) {
            throw new NegocioException("El correo no tiene un formato válido.");
        }
        ECliente c = new ECliente();
        c.setIdcliente(idCliente);
        c.setIdTipoCliente(idTipoCliente);
        c.setNombre(nombre);
        c.setTipoDocumento(tipoDoc);
        c.setDocumento(documento);
        c.setCorreo(correo.isEmpty() ? null : correo);
        return c;
    }

    public String registrar(ECliente c) throws SQLException {
        return dCliente.registrar(c);
    }

    public String actualizar(ECliente c) throws SQLException {
        return dCliente.actualizar(c);
    }

    /** Regla: solo el Administrador puede dar de baja clientes. */
    public String eliminar(int idCliente) throws NegocioException, SQLException {
        if (!Sesion.getInstance().esRol("Administrador")) {
            throw new NegocioException("Solo el Administrador puede dar de baja clientes.");
        }
        if (idCliente <= 0) {
            throw new NegocioException("Seleccione un cliente de la tabla.");
        }
        return dCliente.eliminar(idCliente);
    }

    /** Regla: para pedidos el cliente debe existir y estar ACTIVO. */
    public ECliente buscarParaPedido(String tipoDoc, String documento) throws NegocioException, SQLException {
        documento = documento == null ? "" : documento.trim();
        if (documento.isEmpty()) {
            throw new NegocioException("Ingrese el documento del cliente.");
        }
        ECliente c = dCliente.buscarPorDocumento(tipoDoc, documento);
        if (c == null) {
            throw new NegocioException("No existe un cliente con ese documento.\nRegístrelo primero en el módulo Clientes.");
        }
        if (!"ACTIVO".equals(c.getEstado())) {
            throw new NegocioException("El cliente está INACTIVO, no se le pueden registrar pedidos.");
        }
        return c;
    }
}
