package Entidades;

import java.util.ArrayList;
import java.util.List;

public class EUsuario {

    private int idUsuario;
    private String nombreUsuario;
    private String nombreCompleto;
    private int idRol;
    private String nombreRol;
    private final List<String> permisos = new ArrayList<>();

    public EUsuario() {
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public int getIdRol() {
        return idRol;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }

    public List<String> getPermisos() {
        return permisos;
    }

    public void agregarPermiso(String permiso) {
        permisos.add(permiso);
    }

    public boolean tienePermiso(String permiso) {
        return permisos.contains(permiso);
    }

    public boolean esRol(String rol) {
        return nombreRol != null && nombreRol.equalsIgnoreCase(rol);
    }
}  
