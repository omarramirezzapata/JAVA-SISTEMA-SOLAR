/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import modelos.Circulo;
import modelos.Circulos;
import vistas.PanelCirculos;

/**
 *
 * @author omarramirez
 */
public class OyenteCirculos extends MouseAdapter {
  private final Circulos circulos;
  private PanelCirculos panel;
  private boolean seleccionado;
  private Circulo circuloSeleccionado;

  public OyenteCirculos(Circulos circulos, PanelCirculos panel) {
    this.circulos = circulos;
    this.panel = panel;
  }
  @Override
  public void mousePressed(MouseEvent e){
    for(Circulo circulo:circulos){
      if(circulo.contiene(e.getX(),e.getY())){
        seleccionado=true;
        circuloSeleccionado=circulo;
        break;
      }
    }
  }
  @Override
  public void mouseReleased(MouseEvent e){
    seleccionado=false;
  }
  
  @Override
  public void mouseDragged(MouseEvent e) {
    if(seleccionado){
      circuloSeleccionado.x = e.getX();
      circuloSeleccionado.y = e.getY();
      panel.repaint();
    }
  }

  
  @Override
  public void mouseClicked(MouseEvent e){
    Circulo circulo = new Circulo(e.getX(),e.getY(),10,Color.BLUE);
    circulos.add(circulo);
    panel.repaint();
  }
  
  
}
