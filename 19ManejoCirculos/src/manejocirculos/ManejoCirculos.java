/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package manejocirculos;

import controladores.OyenteCirculos;
import javax.swing.JFrame;
import modelos.Circulos;
import vistas.PanelCirculos;

/**
 *
 * @author omarramirez
 */
public class ManejoCirculos {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    Circulos circulos = new Circulos();                          // MODELO
    PanelCirculos panel = new PanelCirculos(circulos);           // VISTA
    OyenteCirculos oyente = new OyenteCirculos(circulos, panel); // CONTROLADOR
    panel.addEventos(oyente);                                    // REGISTRO
    
    JFrame ventana = new JFrame("CIRCULOS");
    ventana.setSize(800,600);
    ventana.setLocation(100,100);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    ventana.setContentPane(panel);                    // ADD
    ventana.setVisible(true);
    
  }
  
}
