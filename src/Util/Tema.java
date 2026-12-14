package Util;

import java.awt.AWTEvent;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicGraphicsUtils;
import javax.swing.AbstractButton;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;

/**
 * Tema visual "agua" (azul y blanco) para toda la aplicación.
 * Se instala una sola vez al iniciar (Tema.instalar()) y estiliza cada ventana
 * cuando se abre, sin modificar el código generado por NetBeans.
 */
public final class Tema {

    public static final Color AZUL = new Color(0x0B5C8F);
    public static final Color AZUL_OSCURO = new Color(0x083F63);
    public static final Color CELESTE = new Color(0x1FA3D6);
    public static final Color FONDO = new Color(0xEAF4FA);
    public static final Color FILA_PAR = new Color(0xF3F9FD);
    public static final Color TEXTO = new Color(0x1F2D3A);
    public static final Color GRIS = new Color(0x6B7C8A);

    private static final String FUENTE = "Segoe UI";
    private static boolean instalado = false;

    private Tema() {
    }

    public static void instalar() {
        if (instalado) {
            return;
        }
        instalado = true;
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // si falla, se queda con el estilo por defecto
        }
        // Paleta de Nimbus
        UIManager.put("control", FONDO);
        UIManager.put("nimbusBase", AZUL);
        UIManager.put("nimbusBlueGrey", new Color(0x8FB3CC));
        UIManager.put("nimbusFocus", CELESTE);
        UIManager.put("nimbusSelectionBackground", CELESTE);
        UIManager.put("nimbusLightBackground", Color.WHITE);
        UIManager.put("text", TEXTO);
        UIManager.put("defaultFont", new FontUIResource(FUENTE, Font.PLAIN, 13));
        UIManager.put("Button[Enabled].textForeground", Color.WHITE);
        UIManager.put("Button[Default].textForeground", Color.WHITE);
        UIManager.put("Button[Default+Focused].textForeground", Color.WHITE);
        UIManager.put("Button[Focused].textForeground", Color.WHITE);
        UIManager.put("Button[Pressed].textForeground", Color.WHITE);
        UIManager.put("Button[MouseOver].textForeground", Color.WHITE);

        // Cada ventana que se abra se estiliza sola
        Toolkit.getDefaultToolkit().addAWTEventListener(ev -> {
            if (ev.getID() == WindowEvent.WINDOW_OPENED) {
                Window w = ((WindowEvent) ev).getWindow();
                SwingUtilities.invokeLater(() -> estilizarVentana(w));
            }
        }, AWTEvent.WINDOW_EVENT_MASK);
    }

    public static void estilizarVentana(Window w) {
        if (w instanceof JFrame) {
            ((JFrame) w).getContentPane().setBackground(FONDO);
        } else if (w instanceof JDialog) {
            ((JDialog) w).getContentPane().setBackground(FONDO);
        }
        estilizar(w);
        w.repaint();
    }

    private static void estilizar(Component c) {
        if (c instanceof JButton) {
            JButton b = (JButton) c;
            b.putClientProperty("tema.color", colorDe(b.getText()));
            b.setUI(new BotonUI());
            b.setOpaque(false);
            b.setContentAreaFilled(false);
            b.setBorderPainted(false);
            b.setBorder(BorderFactory.createEmptyBorder(7, 18, 7, 18));
            b.setFont(new Font(FUENTE, Font.BOLD, 13));
            b.setForeground(Color.WHITE);
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            b.setFocusPainted(false);
        } else if (c instanceof JTable) {
            estilizarTabla((JTable) c);
        } else if (c instanceof JLabel) {
            JLabel l = (JLabel) c;
            if (l.getFont().getSize() >= 16) {          // los títulos grandes en azul
                l.setForeground(AZUL_OSCURO);
            }
        } else if (c instanceof JViewport) {
            ((JViewport) c).setBackground(Color.WHITE);
        } else if (c instanceof JComponent && c.getClass() == javax.swing.JPanel.class) {
            ((JComponent) c).setOpaque(true);
            c.setBackground(FONDO);
        }
        if (c instanceof Container) {
            for (Component hijo : ((Container) c).getComponents()) {
                estilizar(hijo);
            }
        }
    }

    private static void estilizarTabla(JTable t) {
        t.setRowHeight(26);
        t.setShowGrid(false);
        t.setIntercellSpacing(new java.awt.Dimension(0, 1));
        t.setSelectionBackground(CELESTE);
        t.setSelectionForeground(Color.WHITE);
        t.setFillsViewportHeight(true);
        t.setDefaultRenderer(Object.class, new Filas(false));
        t.setDefaultRenderer(Number.class, new Filas(true));
        t.setDefaultRenderer(Double.class, new Filas(true));
        t.setDefaultRenderer(Integer.class, new Filas(true));
        JTableHeader h = t.getTableHeader();
        if (h != null) {
            h.setDefaultRenderer(new Encabezado());
            h.setReorderingAllowed(false);
            h.setPreferredSize(new java.awt.Dimension(h.getPreferredSize().width, 30));
        }
    }

    /** Color del botón según su función: peligro (rojo), secundario (gris azulado) o principal (azul). */
    private static Color colorDe(String texto) {
        String t = texto == null ? "" : texto.toLowerCase();
        if (t.contains("eliminar") || t.contains("baja") || t.contains("cancelar") || t.contains("quitar")) {
            return new Color(0xC0392B);
        }
        if (t.contains("cerrar") || t.contains("salir") || t.contains("nuevo") || t.contains("limpiar")
                || t.contains("volver") || t.contains("cerrar sesi")) {
            return new Color(0x5F7A8C);
        }
        return AZUL;
    }

    /** Botón plano, redondeado y de color sólido (funciona con cualquier Look and Feel). */
    private static final class BotonUI extends BasicButtonUI {

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton b = (AbstractButton) c;
            Color base = (Color) b.getClientProperty("tema.color");
            if (base == null) {
                base = AZUL;
            }
            Color fondo;
            if (!b.isEnabled()) {
                fondo = new Color(0xC3CFD8);
            } else if (b.getModel().isPressed()) {
                fondo = base.darker().darker();
            } else if (b.getModel().isRollover()) {
                fondo = base.brighter();
            } else {
                fondo = base;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fondo);
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 12, 12);
            g2.dispose();
            super.paint(g, c);
        }

        @Override
        protected void paintText(Graphics g, JComponent c, Rectangle textRect, String text) {
            AbstractButton b = (AbstractButton) c;
            FontMetrics fm = g.getFontMetrics(b.getFont());
            g.setFont(b.getFont());
            g.setColor(b.isEnabled() ? Color.WHITE : new Color(0xF4F8FA));
            BasicGraphicsUtils.drawStringUnderlineCharAt(g, text, b.getDisplayedMnemonicIndex(),
                    textRect.x, textRect.y + fm.getAscent());
        }
    }

    /** Filas con color alterno. */
    private static final class Filas extends DefaultTableCellRenderer {

        private final boolean derecha;

        Filas(boolean derecha) {
            this.derecha = derecha;
        }

        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foco, int fila, int col) {
            super.getTableCellRendererComponent(t, v, sel, false, fila, col);
            setHorizontalAlignment(derecha ? RIGHT : LEFT);
            setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
            if (sel) {
                setBackground(CELESTE);
                setForeground(Color.WHITE);
            } else {
                setBackground(fila % 2 == 0 ? Color.WHITE : FILA_PAR);
                setForeground(TEXTO);
            }
            return this;
        }
    }

    /** Encabezado azul con texto blanco. */
    private static final class Encabezado extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foco, int fila, int col) {
            super.getTableCellRendererComponent(t, v, false, false, fila, col);
            setBackground(AZUL);
            setForeground(Color.WHITE);
            setFont(new Font(FUENTE, Font.BOLD, 13));
            setHorizontalAlignment(LEFT);
            setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
            setOpaque(true);
            return this;
        }
    }
}
