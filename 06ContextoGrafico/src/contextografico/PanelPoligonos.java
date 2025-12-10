package contextografico;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class PanelPoligonos extends JPanel{
  
  public PanelPoligonos(){
    this.setBackground(Color.CYAN);
  }
  
  @Override
  public void paintComponent(Graphics g){
    super.paintComponent(g);
    
    // Coordenadas base 
    int[] x1 = {100, 280, 320, 240, 200, 90};
    int[] y1 = {100, 200, 240, 380, 380, 120};
    
    // Primer polígono (contorno)
    g.setColor(Color.BLACK);
    g.drawPolygon(x1, y1, x1.length);
    
    // Segundo polígono (relleno azul), 
    int[] x2 = new int[x1.length];
    int[] y2 = new int[x1.length];
    for(int i=0; i<x1.length; i++){
      x2[i] = x1[i] + 400;  
      y2[i] = y1[i]; 
    }
    g.setColor(Color.BLUE);
    g.fillPolygon(x2, y2, x2.length);
    
    // Tercer polígono (polilínea roja), desplazado hacia abajo
    int[] y3 = new int[y1.length];
    for(int i=0; i<y1.length; i++){
      y3[i] = y1[i] + 400;  
    }
    g.setColor(Color.RED);
    g.drawPolyline(x1, y1, 6);
  }
}
