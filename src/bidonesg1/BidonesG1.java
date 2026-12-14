package bidonesg1;

import Presentacion.FrmLogin;
import javax.swing.UIManager;

public class BidonesG1 {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
        }
        java.awt.EventQueue.invokeLater(() -> new FrmLogin().setVisible(true));
    }
}