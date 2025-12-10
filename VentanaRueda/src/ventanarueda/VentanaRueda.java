package ventanarueda;

import javax.swing.JFrame;

/**
 *
 * @author omarramirez
 */

public class VentanaRueda {
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Circulo");
        ventana.setSize(500, 500);
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setContentPane(new PanelRueda());
        ventana.setVisible(true);
    }
}
