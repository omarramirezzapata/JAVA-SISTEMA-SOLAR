/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventoraton;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import modelos.Circulo;
import vistas.PanelCirculo;

/**
 *
 * @author omarramirez
 */
public class OyenteRaton extends MouseAdapter{
  private Circulo circulo;    //MODELO
  private PanelCirculo panel;  //VISTA
  private boolean seleccionado;
  private int deltaX;
  private int deltaY;

    public OyenteRaton(Circulo circulo, PanelCirculo panel) {
      this.circulo = circulo;
      this.panel = panel;
    }
  
  @Override
  public void mousePressed(MouseEvent e) {
    if(circulo.contiene(e.getX(), e.getY())){
      seleccionado = true;
    deltaX = e.getX() - circulo.x;
    deltaY = e.getY() - circulo.y;
      }
  }

  @Override
  public void mouseReleased(MouseEvent e) {
    seleccionado = false;
  }
  

  @Override
  public void mouseDragged(MouseEvent e) {
    if(seleccionado == true){
    circulo.x = e.getX() - deltaX;
    circulo.y = e.getY() - deltaY;
    }
    panel.repaint();
  }

  @Override
  public void mouseMoved(MouseEvent e) {
    panel.repaint();
  }
}  


  

