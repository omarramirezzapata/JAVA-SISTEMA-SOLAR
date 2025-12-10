package componentes;

import javax.swing.JFrame;

/**
 *
 * @author DiegoML
 */
public class Componentes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        JFrame ventana = new JFrame("VENTANA CON HERENCIA");
        ventana.setSize(800, 600);
        ventana.setLocation(200, 100);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setContentPane(new PanelComponentes());
        ventana.setVisible(true);
    }

}