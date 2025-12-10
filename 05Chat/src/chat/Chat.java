/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chat;


import javax.swing.JFrame;

/**
 *
 * @author omarramirez
 */
public class Chat {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    VentanaChat ventana = new VentanaChat();
    PanelChat panel = new PanelChat();
    ventana.setSize(800,600);
    ventana.setLocation(199,199);
    ventana.setVisible(true);
    ventana.setContentPane(panel);
    
  }
  
}
