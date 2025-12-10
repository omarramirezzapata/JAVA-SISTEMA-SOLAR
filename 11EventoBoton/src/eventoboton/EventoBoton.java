package eventoboton;

import javax.swing.JFrame;

/**
 *
 * @author omarr
 */
public class EventoBoton {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    JFrame ventana = new JFrame ("Eventos de boton");
    PanelEventoBoton panel = new PanelEventoBoton();    //PANEL
    OyenteEventoBoton oyente = new OyenteEventoBoton(panel); //OYENTE
    panel.addEventos(oyente);                           // REGISTRO
    ventana.setSize(800,600);
    ventana.setLocation(100,100);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    ventana.setContentPane(panel);
    ventana.setVisible(true);
  }
  
}
