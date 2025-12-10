/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vistas;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import javax.swing.JPanel;
import modelos.Circulos;

/**
 *
 * @author omarramirez
 */
public class PanelCirculos extends JPanel {   // ORIGEN DE EVENTOS
  private Circulos circulos;

  public PanelCirculos(Circulos circulos) {
    this.circulos = circulos;
    setBackground(Color.CYAN);
  }
  
  public void addEventos(MouseAdapter oyente){
    this.addMouseListener(oyente);
    this.addMouseMotionListener(oyente);
    this.addMouseWheelListener(oyente);
  } 
  @Override
  public void paintComponent(Graphics g){
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D)g;
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON);
    circulos.dibujar(g);
  }
  
  
}
