package contextografico;

import java.awt.Graphics;
import javax.swing.JPanel;
import static java.awt.Color.*;

/**
 *
 * @author rafael
 */
public class PanelArcos extends JPanel{
  
  @Override
  public void paintComponent(Graphics g){
    super.paintComponent(g);
    
    // === RECTÁNGULOS) ===
    g.setColor(RED);
    g.drawRect(80, 70, 160, 160);   
    g.drawRect(320, 70, 160, 160);  
    g.drawRect(560, 70, 160, 160);  
    
    // === ARCOS  ===
    g.setColor(BLACK);
    g.drawArc(80, 70, 160, 160, 0, 360);    
    g.drawArc(320, 70, 160, 160, 0, 110);   
    g.drawArc(560, 70, 160, 160, 0, -270);  
    
    // === ARCOS rellenos ===
    g.setColor(ORANGE);
    g.fillArc(80, 300, 160, 140, 0, 700);       
    g.fillArc(320, 300, 160, 140, 270, -90);   
    g.fillArc(560, 300, 160, 140, 0, -270);    
    
    // Bordes negros de los arcos rellenos
    g.setColor(BLACK);
    g.drawArc(80, 300, 160, 140, 0, 700);
    g.drawArc(320, 300, 160, 140, 270, -90);
    g.drawArc(560, 300, 160, 140, 0, -270);
    
    // === LÍNEAS extras (también al doble) ===
    g.drawLine(400, 370, 320, 370);  
    g.drawLine(400, 440, 400, 370);   
    g.drawLine(640, 300, 640, 370);   
    g.drawLine(720, 370, 640, 370);   
  }
}