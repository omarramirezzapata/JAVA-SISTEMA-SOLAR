package simbolo;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/**
 *
 * @author omarr
 */
public class PanelSimbolo extends JPanel {
  
  public PanelSimbolo(){
    setBackground(Color.CYAN);
  }
  @Override
   public void paintComponent(Graphics gr){
     super.paintComponent(gr);  // paintComponent de la clase JPanel
     Graphics2D g = (Graphics2D) gr; // Dibuja bonito
     g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
             RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
     int ancho = this.getWidth();
     int alto = this.getHeight();
     // Pone el origen en el centro del panel
     g.translate(ancho / 2, alto / 2);
     g.drawLine(-ancho / 2, 0, ancho / 2, 0); // Linea horizontal
     g.drawLine(0, -alto / 2, 0, alto / 2); // Linea Vertical
     int rExt = alto/2-50;
     g.setColor(Color.YELLOW);
     g.fillOval(-rExt, -rExt, 2*rExt, 2*rExt);     
     g.setColor(Color.BLACK);
     g.drawOval(-rExt, -rExt, 2*rExt, 2*rExt);
   }
}
