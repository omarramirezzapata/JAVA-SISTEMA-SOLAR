package contextografico;

import java.awt.Color;
import static java.awt.Color.ORANGE;
import static java.awt.Color.YELLOW;
import java.awt.Graphics;
import javax.swing.JPanel;

/**
 *
 * @author omarr
 */
public class PanelPrimitivas extends JPanel{
  
  public PanelPrimitivas(){
  setBackground(Color.CYAN);
}
  
  @Override
  public void paintComponent(Graphics g){
    super.paintComponent(g);
    
    // Lineas
    g.setColor(Color.RED);
    g.drawLine(10, 60, 760, 60);
    
    // Rectangulo
    g.setColor(Color.BLACK);
    g.drawRect(10, 120, 180, 110);
    g.fillRect(220, 120, 180,110);
    
    // Rectángulos redondeados
    g.setColor(ORANGE);
    g.fillRoundRect(430, 120, 180, 110, 100, 100); 
    g.drawRoundRect(640, 120, 180, 110, 40, 40); 
    
    // Rectángulos 3D
    g.setColor(YELLOW);
    g.draw3DRect(10, 300, 180, 110, true);  
    g.fill3DRect(220, 300, 180, 110, true);  
    
    
  }
}