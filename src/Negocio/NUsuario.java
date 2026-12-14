package Negocio;

import Datos.DGestionUsuario;
import Datos.DUsuario;
import Entidades.EUsuario;
import Util.ItemCombo;
import Util.Sesion;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Reglas de negocio de autenticación y gestión de usuarios. */
public class NUsuario {

    private final DUsuario dUsuario = new DUsuario();
    private final DGestionUsuario dGestion = new DGestionUsuario();

    // ---------- Autenticación ----------
    public EUsuario iniciarSesion(String usuario, char[] clave) throws NegocioException, SQLException {
        usuario = usuario == null ? "" : usuario.trim();
        if (usuario.isEmpty() && clave.length == 0) {
            throw new NegocioException("Ingrese su usuario y contraseña.");
        }
        if (usuario.isEmpty()) {
            throw new NegocioException("Ingrese su usuario.");
        }
        if (clave.length == 0) {
            throw new NegocioException("Ingrese su contraseña.");
        }
        if (usuario.length() > 50) {
            throw new NegocioException("El usuario no puede pasar de 50 caracteres.");
        }
        EUsuario u = dUsuario.login(usuario, new String(clave));
        Sesion.getInstance().iniciar(u);
        return u;
    }

    public void cerrarSesion() {
        Sesion.getInstance().cerrar();
    }

    // ---------- Gestión ----------
    public ArrayList<ItemCombo> listarRoles() throws SQLException {
        return dGestion.listarRoles();
    }

    public List<Object[]> listarUsuarios() throws SQLException {
        return dGestion.listarUsuarios();
    }

    public String registrar(String usuario, String clave, String nombre, String telefono, int idRol)
            throws NegocioException, SQLException {
        usuario = usuario == null ? "" : usuario.trim();
        nombre = nombre == null ? "" : nombre.trim();
        if (usuario.isEmpty() || nombre.isEmpty() || clave == null || clave.isEmpty()) {
            throw new NegocioException("Complete usuario, nombre completo y contraseña.");
        }
        if (idRol <= 0) {
            throw new NegocioException("Seleccione el rol.");
        }
        return dGestion.registrar(usuario, clave, nombre, telefono, idRol);
    }

    public String actualizar(int idUsuario, String nombre, String telefono, int idRol)
            throws NegocioException, SQLException {
        if (idUsuario <= 0) {
            throw new NegocioException("Seleccione un usuario de la tabla.");
        }
        if (idRol <= 0) {
            throw new NegocioException("Seleccione el rol.");
        }
        return dGestion.actualizar(idUsuario, nombre, telefono, idRol);
    }

    /** Regla: nadie puede desactivar su propia cuenta con la sesión abierta. */
    public String cambiarEstado(int idUsuario, String estadoActual) throws NegocioException, SQLException {
        if (idUsuario == Sesion.getInstance().getUsuario().getIdUsuario()) {
            throw new NegocioException("No puede desactivar su propia cuenta mientras tiene la sesión iniciada.");
        }
        String nuevo = "ACTIVO".equals(estadoActual) ? "INACTIVO" : "ACTIVO";
        return dGestion.cambiarEstado(idUsuario, nuevo);
    }

    public String cambiarClave(int idUsuario, String claveNueva) throws NegocioException, SQLException {
        if (idUsuario <= 0) {
            throw new NegocioException("Seleccione un usuario de la tabla.");
        }
        if (claveNueva == null || claveNueva.isEmpty()) {
            throw new NegocioException("Escriba la nueva contraseña.");
        }
        return dGestion.cambiarClave(idUsuario, claveNueva);
    }
}
