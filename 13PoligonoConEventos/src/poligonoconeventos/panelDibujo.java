package poligonoconeventos;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

/**
 *
 * @author omarramirez
 */
public class panelDibujo extends JPanel{
  
  private int numLados;
  
  public panelDibujo() {
    setBackground(Color.CYAN);
  }
  
  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    int ancho = this.getWidth();
    int alto = this.getHeight();
    int radio = Math.min(ancho, alto) / 2 -30;
    g.translate(ancho / 2, alto / 2);
    g.drawOval(-radio, -radio, 2 * radio, 2 * radio);
    if(numLados>2){
      int[] x = new int[numLados];
      int[] y = new int[numLados];
      
      double angulo = 360.0/numLados;
      
      for(int i=0;i<numLados;i++){
        double rad = Math.toRadians(-90+i*angulo);
        x[i] = (int)(radio*Math.cos(rad));
        y[i] = (int)(radio*Math.sin(rad));
      }
      
      g.fillPolygon(x, y, x.length);
    }
 
  }

  /**
   * @return the numLados
   */
  public int getNumLados() {
    return numLados;
  }

  /**
   * @param numLados the numLados to set
   */
  public void setNumLados(int numLados) {
    this.numLados = numLados;
  }
  
}
