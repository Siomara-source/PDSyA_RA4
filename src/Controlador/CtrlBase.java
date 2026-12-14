package Controlador;

import Negocio.NegocioException;
import Util.Sesion;
import java.sql.SQLException;

public abstract class CtrlBase<V extends IVistaBase> {

    protected final V vista;

    protected CtrlBase(V vista) {
        this.vista = vista;
    }

    protected boolean autorizado(String permiso, String mensajeSinPermiso) {
        if (!Sesion.getInstance().tienePermiso(permiso)) {
            vista.aviso(mensajeSinPermiso);
            return false;
        }
        return true;
    }

    protected void errorBD(SQLException ex) {
        String estado = ex.getSQLState();
        if (estado != null && !"45000".equals(estado)) {
            vista.aviso("No se pudo conectar con la base de datos. Revise que MySQL esté encendido en XAMPP.");
        } else {
            vista.aviso(ex.getMessage());
        }
    }

    protected void reglaIncumplida(NegocioException ex) {
        vista.aviso(ex.getMessage());
    }
}
