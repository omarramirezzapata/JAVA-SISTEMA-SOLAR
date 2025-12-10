package poligono;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import javax.swing.JPanel;
import util.Archivo;

/**
 *
 * @author omarr
 */
public class PanelPoligono extends JPanel {
  private int[] x;
  private int[] y;

  public PanelPoligono(){
    setBackground(Color.CYAN);
    abrirArchivo();
  }
   
  public void abrirArchivo(){
    String archivo="/datos/Triangulo.txt";
    ArrayList<String> lineasOriginal =
            Archivo.leerArchivo(getClass().getResourceAsStream(archivo));
    ArrayList<String> lineas=new ArrayList();
    for(String linea:lineasOriginal){
      String lineaLimpia=linea.replace(",","").trim();
      if(lineaLimpia.length()>0){
        lineas.add(linea);
      }
    }
    x = new int[lineas.size()];
    y = new int[lineas.size()];
    int i=0;
    for (String linea:lineas){
      System.out.println("linea="+linea+"%%");
      String[] tokens=linea.split(",");
      x[i]=Integer.parseInt(tokens[0].trim());
      y[i++]=Integer.parseInt(tokens[1].trim());
    }
  }
  @Override
   public void paintComponent(Graphics g){
     super.paintComponent(g);
     g.fillPolygon(x, y, x.length); 
   }
  
  
}
