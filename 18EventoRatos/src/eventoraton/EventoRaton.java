/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eventoraton;

import java.awt.Color;
import javax.swing.JFrame;
import modelos.Circulo;
import vistas.PanelCirculo;

/**
 *
 * @author omarramirez
 */
public class EventoRaton {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    Circulo circulo = new Circulo(385,280,100,Color.BLUE);    // MODELO  400,300,100
    PanelCirculo panel = new PanelCirculo(circulo);           // VISTA
    OyenteRaton oyente = new OyenteRaton(circulo,panel);
    panel.addEventos(oyente);
    JFrame ventana = new JFrame("EVENTOS DE RATÓN");
    ventana.setSize(800, 600);
    ventana.setLocation(100, 100);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    ventana.setContentPane(panel);                            // ADD
    ventana.setVisible(true);
            
  }
  
}
