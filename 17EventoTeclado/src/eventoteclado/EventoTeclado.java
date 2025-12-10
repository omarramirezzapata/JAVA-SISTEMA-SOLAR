package eventoteclado;

import java.awt.Color;
import javax.swing.JFrame;
import modelos.Circulo;
import vistas.PanelCirculo;

/**
 *
 * @author omarramirez
 */
public class EventoTeclado {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    Circulo circulo = new Circulo(385,280,100,Color.BLUE);    // MODELO  400,300,100
    PanelCirculo panel = new PanelCirculo(circulo);           // VISTA 
    OyenteTeclado oyente = new OyenteTeclado(circulo, panel); // CONTROLADOR
    panel.addEventos(oyente);                                 // REGISTRO
    JFrame ventana = new JFrame("EVENTOS DE TECLADO");
    ventana.setSize(800,600);
    ventana.setLocation(100,100);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    ventana.setContentPane(panel);                            // ADICIONAR VISTA
    ventana.setVisible(true);
    
  }
  
}
