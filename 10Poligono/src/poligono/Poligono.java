package poligono;

import javax.swing.JFrame;

/**
 *
 * @author omarr
 */
public class Poligono {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    JFrame ventana = new JFrame("Poligonos");
    ventana.setSize(800,600);
    ventana.setLocation(100, 100);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    ventana.setContentPane(new PanelPoligono());
    ventana.setVisible(true);

    
  }
  
}
