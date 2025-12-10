package contextografico;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

/**
 *
 * @author omarr
 */
public class PanelLetras extends JPanel {
  
  public PanelLetras(){
    setBackground(Color.CYAN);
    
  }
  @Override
  public void paintComponent(Graphics g){
    super.paintComponent(g);
    
    g.setColor(Color.BLUE);
    g.drawString("Mensaje en azul", 20, 20);
    
   g.setColor(new Color(100, 100, 0));
   g.drawString("Mensaje en otro color", 400, 20);
   System.out.println(g.getFont().getFontName());
   System.out.println(g.getFont().getSize());

   Font f1 = new Font("Times New Roman", Font.BOLD, 24);
   g.setFont(f1);
   g.setColor(Color.RED);
   g.drawString("Mensaje en Times New Roman", 20, 450);
   System.out.println(g.getFont().getSize());
   System.out.println(g.getFont().getFontName());

   Font f2 = new Font("Comic Sans MS", Font.BOLD | Font.ITALIC, 18);
   g.setFont(f2);
   g.setColor(Color.MAGENTA);
   g.drawString("Mensaje en Courier", 400, 450);
   System.out.println(g.getFont().getSize());
   
   String nombre = "/imagenes/duke-unam.jpeg";
   ImageIcon img = new ImageIcon(getClass().getResource(nombre));
   Image imagen = img.getImage();
   
   int anchoI = imagen.getWidth(this);
   int altoI = imagen.getHeight(this);
   
   int ancho = this.getWidth();
   int alto = this.getHeight();
   
   int xI = (ancho-anchoI)/2;
   int yI = (alto-altoI)/2;
   
   g.drawImage(imagen, xI, yI, this);
   
   

  }
  
}