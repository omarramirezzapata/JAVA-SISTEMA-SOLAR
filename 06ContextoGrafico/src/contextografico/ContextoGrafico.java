package contextografico;

import javax.swing.JFrame;

/**
 *
 * @author omarr
 */
public class ContextoGrafico {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    JFrame ventana = new JFrame("Contexto grafico");
    ventana.setContentPane(new PanelContextoGrafico());
    ventana.setSize(1000,800);
    ventana.setLocation(100,100);
    ventana.setVisible(true);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   
  }
  
}