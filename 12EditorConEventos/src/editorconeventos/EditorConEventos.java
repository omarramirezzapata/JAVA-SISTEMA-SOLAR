package editorconeventos;

/**
 *
 * @author omarr
 */
public class EditorConEventos {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    VentanaEditor ventana = new VentanaEditor(); // OYENTE
    ventana.addEventos();                        // REGISTRO
    ventana.setSize(800,600);
    ventana.setLocation(100,100);
    ventana.setVisible(true);
    
  }
  
}



  