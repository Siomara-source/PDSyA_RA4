package Controlador;

import Negocio.NUsuario;
import Negocio.NegocioException;
import java.sql.SQLException;
import java.util.Arrays;

public class CtrlLogin extends CtrlBase<CtrlLogin.IVistaLogin> {

    public interface IVistaLogin extends IVistaBase {

        void mostrarError(String mensaje);

        void limpiarMensaje();

        void enfocarUsuario();

        void enfocarClave();

        void limpiarClave();

        void iniciarBloqueo(int segundos);

        void abrirPrincipal();
    }

    private static final int MAX_INTENTOS = 3;
    private static final int SEGUNDOS_BLOQUEO = 15;

    private final NUsuario nUsuario = new NUsuario();
    private int intentos = 0;

    public CtrlLogin(IVistaLogin vista) {
        super(vista);
    }

    public void iniciarSesion(String usuario, char[] clave) {
        try {
            nUsuario.iniciarSesion(usuario, clave);
            vista.limpiarMensaje();
            vista.abrirPrincipal();
        } catch (NegocioException ex) {          // validación: no cuenta como intento fallido
            vista.mostrarError(ex.getMessage());
            if (usuario == null || usuario.trim().isEmpty() || usuario.trim().length() > 50) {
                vista.enfocarUsuario();
            } else {
                vista.enfocarClave();
            }
        } catch (SQLException ex) {
            String estado = ex.getSQLState();
            if (estado != null && !"45000".equals(estado)) {
                vista.mostrarError("No se pudo conectar con la base de datos. Revise que MySQL esté encendido en XAMPP.");
                return;                          // tampoco cuenta como intento fallido
            }
            intentos++;
            vista.limpiarClave();
            vista.enfocarClave();
            vista.mostrarError(ex.getMessage() + " (Intento " + intentos + " de " + MAX_INTENTOS + ")");
            if (intentos >= MAX_INTENTOS) {
                vista.iniciarBloqueo(SEGUNDOS_BLOQUEO);
            }
        } finally {
            Arrays.fill(clave, '0');
        }
    }

    public void reiniciarIntentos() {
        intentos = 0;
    }
}
