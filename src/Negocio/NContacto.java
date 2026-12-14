package Negocio;

import Datos.DContacto;
import Util.ItemCombo;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Reglas de negocio de teléfonos y direcciones del cliente. */
public class NContacto {

    private final DContacto dContacto = new DContacto();

    public List<Object[]> listarTelefonos(int idCliente) throws SQLException {
        return dContacto.listarTelefonos(idCliente);
    }

    public List<Object[]> listarDirecciones(int idCliente) throws SQLException {
        return dContacto.listarDirecciones(idCliente);
    }

    public ArrayList<ItemCombo> listarZonas() throws SQLException {
        return dContacto.listarZonas();
    }

    public String registrarTelefono(int idCliente, String numero, String etiqueta, boolean principal)
            throws NegocioException, SQLException {
        if (numero == null || numero.trim().isEmpty()) {
            throw new NegocioException("Ingrese el número de teléfono.");
        }
        return dContacto.registrarTelefono(idCliente, numero.trim(), etiqueta, principal);
    }

    public String registrarDireccion(int idCliente, int idZona, String etiqueta, String sede, String direccion,
                                     String referencia, String contacto, String telefonoContacto)
            throws NegocioException, SQLException {
        if (idZona <= 0) {
            throw new NegocioException("Seleccione la zona.");
        }
        if (etiqueta == null || etiqueta.trim().isEmpty()) {
            throw new NegocioException("Ingrese una etiqueta (ejemplo: Casa, Oficina, Sede Norte).");
        }
        if (direccion == null || direccion.trim().isEmpty()) {
            throw new NegocioException("Ingrese la dirección.");
        }
        return dContacto.registrarDireccion(idCliente, idZona, etiqueta.trim(), sede, direccion.trim(),
                referencia, contacto, telefonoContacto);
    }
}
