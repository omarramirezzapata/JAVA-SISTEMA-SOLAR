package eventoboton;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author omarr
 */
public class OyenteEventoBoton implements ActionListener{
  private PanelEventoBoton panel;
  
  public OyenteEventoBoton (PanelEventoBoton panel){
    this.panel = panel;
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    Component origen=(Component)e.getSource();
  switch (origen.getName()){
    case "azul" -> {
      System.out.println("Boton Azul");
      panel.setBackground(Color.BLUE);
    }
    case "verde" -> {
      System.out.println("Boton Verde");
      panel.setBackground(Color.GREEN);
    }
    default -> {
      System.out.println("No conozco el boton");
    }
  }
//    System.out.println("Se ejecuta el metodo actionPerformed");
//    System.out.println("ActionPerformed="+e.getActionCommand());
//    System.out.println("Source         ="+e.getSource());
//    System.out.println("Paremeters     ="+e.paramString());
//    System.out.println("toString       ="+e.toString());
  }
  
}
