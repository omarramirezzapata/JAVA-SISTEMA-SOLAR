package modelos;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

/**
 *
 * @author omarramirez
 */
public class Circulo extends Point implements Dibujable{
  private int radio;
  private Color color;
  
  public Circulo(int x , int y, int radio, Color color){
    super(x, y);
    this.radio = radio;
    this.color = color;
  }
  
  public Circulo(){
    this(0, 0, 0, Color.BLACK);
  }
  
  public double getArea(){
    return Math.PI*radio*radio;
  }
  public double getPerimetro(){
    return Math.PI*radio*2;
  }
  public int getRadio() {
    return radio;
  }

  public void setRadio(int radio) {
    this.radio = radio;
  }

  public Color getColor() {
    return color;
  }

  public void setColor(Color color) {
    this.color = color;
  }

  @Override
  public void dibujar(Graphics g) {
    g.setColor(color);
    g.fillOval(x-radio, y-radio, 2*radio, 2*radio);
    g.setColor(Color.BLACK);
    g.drawOval(x-radio, y-radio, 2*radio, 2*radio);
  }
  
  @Override
  public String toString(){
    return "("+x+","+y+")";
  }
  
public boolean contiene(int px, int py) {
    return this.distance(px, py) <= this.radio;
}

  
  public boolean contiene (Point p){
    return contiene(p.x, p.y);
  }
  
}
  