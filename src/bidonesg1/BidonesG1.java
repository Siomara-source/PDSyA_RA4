package bidonesg1;

import Presentacion.FrmLogin;
import Util.Tema;

public class BidonesG1 {

    public static void main(String[] args) {
        Tema.instalar();   // tema visual azul y blanco para todas las ventanas
        java.awt.EventQueue.invokeLater(() -> new FrmLogin().setVisible(true));
    }
}
