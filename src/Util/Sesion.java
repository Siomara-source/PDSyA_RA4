package Util;

import Entidades.EUsuario;

public final class Sesion {

    private static Sesion instance;
    private EUsuario usuario;

    private Sesion() {
    }

    public static synchronized Sesion getInstance() {
        if (instance == null) {
            instance = new Sesion();
        }
        return instance;
    }

    public void iniciar(EUsuario usuario) {
        this.usuario = usuario;
    }

    public void cerrar() {
        this.usuario = null;
    }

    public EUsuario getUsuario() {
        return usuario;
    }

    public boolean haySesion() {
        return usuario != null;
    }

    public boolean tienePermiso(String permiso) {
        return usuario != null && usuario.tienePermiso(permiso);
    }

    public boolean esRol(String rol) {
        return usuario != null && usuario.esRol(rol);
    }
}