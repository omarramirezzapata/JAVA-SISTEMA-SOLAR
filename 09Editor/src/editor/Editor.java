package editor;

import javax.swing.JFrame;
/**
 *
 * @author omarr
 */
public class Editor {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    JFrame ventana = new JFrame("Editor simple");
    ventana.setSize(800,600);
    ventana.setLocation(200,100);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    ventana.setContentPane(new PanelEditor());
    ventana.setVisible(true);
    
  }
  
}
