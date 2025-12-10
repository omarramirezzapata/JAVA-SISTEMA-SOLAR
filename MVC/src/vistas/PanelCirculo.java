package vistas;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.MouseAdapter;
import javax.swing.JPanel;
import modelos.Circulo;

/**
 *
 * @author omarramirez
 */
public class PanelCirculo extends JPanel{
  
  private final Circulo circulo;    //MODELO
  
  public  PanelCirculo(Circulo circulo){
    this.circulo = circulo;
    this.setBackground(Color.CYAN);
  }
  
  public void addEventos(KeyAdapter oyente){
    this.addKeyListener(oyente);
    this.setFocusable(true);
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
    circulo.dibujar(g);
    g.drawString(circulo.toString(), 10, this.getHeight()-10);
    Point puntero = this.getMousePosition();
    if(puntero!=null){
      g.drawString("("+puntero.x+","+puntero.y+")",
              this.getWidth()-70,this.getHeight()-10);
    }
  }
}
