package miprimeraventana;

import java.awt.Color;
import javax.swing.JFrame;

/**
 *
 * @author omarramirez
 */
public class MiPrimeraVentana {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    JFrame ventana = new JFrame("Mi primera ventana");
    ventana.setSize(800,600);
    ventana.setLocation(100,100);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    ventana.setVisible(true);
    ventana.getContentPane().setBackground(Color.RED);
    ventana.setBackground(Color.BLACK);
  }
  
}
