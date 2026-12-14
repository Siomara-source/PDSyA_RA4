package Controlador;

import Entidades.ECliente;
import Negocio.NCliente;
import Negocio.NegocioException;
import Util.ItemCombo;
import Util.Sesion;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CtrlCliente extends CtrlBase<CtrlCliente.IVistaCliente> {

    public interface IVistaCliente extends IVistaBase {

        void mostrarTipos(List<ItemCombo> tipos);

        void mostrarClientes(List<ECliente> clientes);

        void limpiarFormulario();
    }

    private final NCliente nCliente = new NCliente();
    private List<ECliente> lista = new ArrayList<>();   
    private List<ItemCombo> tipos = new ArrayList<>();  

    public CtrlCliente(IVistaCliente vista) {
        super(vista);
    }

    public boolean autorizado() {
        return autorizado("GESTIONAR_CLIENTES", "Su rol no tiene permiso para gestionar clientes.");
    }

    public boolean esAdmin() {
        return Sesion.getInstance().esRol("Administrador");
    }

    public void iniciar() {
        cargarTipos();
        cargarClientes();
    }

    private void cargarTipos() {
        try {
            tipos = nCliente.listarTipos();
            vista.mostrarTipos(tipos);
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void cargarClientes() {
        try {
            lista = nCliente.listar();
            vista.mostrarClientes(lista);
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    public ECliente getCliente(int filaModelo) {
        return lista.get(filaModelo);
    }

    public int indiceDeTipo(int idTipoCliente) {
        for (int i = 0; i < tipos.size(); i++) {
            if (tipos.get(i).getId() == idTipoCliente) {
                return i;
            }
        }
        return -1;
    }

    public void registrar(int indiceTipo, String nombre, String tipoDoc, String documento, String correo) {
        try {
            ECliente c = nCliente.armar(0, idTipo(indiceTipo), nombre, tipoDoc, documento, correo);
            procesarResultado(nCliente.registrar(c));
        } catch (NegocioException ex) {
            reglaIncumplida(ex);
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    public void actualizar(String idTexto, int indiceTipo, String nombre, String tipoDoc,
                           String documento, String correo) {
        if (idTexto == null || idTexto.isEmpty()) {
            vista.aviso("Seleccione un cliente de la tabla.");
            return;
        }
        try {
            ECliente c = nCliente.armar(Integer.parseInt(idTexto), idTipo(indiceTipo), nombre, tipoDoc,
                    documento, correo);
            procesarResultado(nCliente.actualizar(c));
        } catch (NegocioException ex) {
            reglaIncumplida(ex);
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    public void darDeBaja(String idTexto, String nombre) {
        if (idTexto == null || idTexto.isEmpty()) {
            vista.aviso("Seleccione un cliente de la tabla.");
            return;
        }
        if (!vista.confirmar("Confirmar", "¿Dar de baja al cliente " + nombre + "?")) {
            return;
        }
        try {
            procesarResultado(nCliente.eliminar(Integer.parseInt(idTexto)));
        } catch (NegocioException ex) {
            reglaIncumplida(ex);
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    public ECliente clienteActivo(int filaModelo) {
        if (filaModelo < 0) {
            vista.aviso("Seleccione un cliente de la tabla.");
            return null;
        }
        ECliente c = lista.get(filaModelo);
        if (!"ACTIVO".equals(c.getEstado())) {
            vista.aviso("El cliente está INACTIVO.");
            return null;
        }
        return c;
    }

    private int idTipo(int indice) {
        return indice >= 0 && indice < tipos.size() ? tipos.get(indice).getId() : 0;
    }

    private void procesarResultado(String mensaje) {
        boolean ok = mensaje != null && mensaje.contains("correctamente");
        if (ok) {
            vista.informar("Listo", mensaje);
            cargarClientes();
            vista.limpiarFormulario();
        } else {
            vista.aviso(mensaje);
        }
    }
}
