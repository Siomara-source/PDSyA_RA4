package Controlador;

public interface IVistaBase {

    void aviso(String mensaje);

    void informar(String titulo, String mensaje);

    boolean confirmar(String titulo, String mensaje);
}
