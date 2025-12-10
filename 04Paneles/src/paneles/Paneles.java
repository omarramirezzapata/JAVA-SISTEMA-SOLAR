package paneles;

import javax.swing.JFrame;

/**
 *
 * @author omarr
 */
public class Paneles {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      JFrame ventana = new JFrame("Ventana con paneles");
      ventana.setJMenuBar( new BarraConImagenes());
      ventana.setContentPane(new PanelMezclado());
      ventana.setSize(800,600);
      ventana .setLocation(100,100);
      ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      ventana.setVisible(true);
    }

}