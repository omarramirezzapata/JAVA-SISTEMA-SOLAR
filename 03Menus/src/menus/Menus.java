package menus;

import javax.swing.JFrame;
import util.Ambiente;

/**
 *
 * @author Omar Ramirez
 */
public class Menus {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Ambiente.setAmbiente("Nimbus");
        JFrame ventana = new JFrame("VENTANA CON MENUS");
        ventana.setJMenuBar(new BarraMenu()); // Barra de menus
        ventana.setSize(800,600);
        ventana.setLocation(100, 100);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setVisible(true);
     
    }

}