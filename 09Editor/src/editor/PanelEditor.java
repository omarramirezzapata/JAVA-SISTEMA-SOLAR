package editor;

import java.io.File;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import util.Archivo;

/**
 *
 * @author omarr
 */
public class PanelEditor extends javax.swing.JPanel {

  /**
   * Creates new form PanelEditor
   */
  public PanelEditor() {
    initComponents();
    abrirArchivo();
//    ArrayList<String> Lineas=Archivo.leerArchivo(
//      getClass().getResource("/archivos/PanelPoligonos.java").getPath());
//    for(String linea:Lineas){
//      areaTexto.append(linea+ "/n");
//    }
  }
  
  public void abrirArchivo(){
    try {
      String nombre= "/archivos/Himno ITV.txt";
//      URL url = getClass().getResource(nombre);
//      System.out.println(url.getPath());
//    String correcto=url.getPath().replace("%20", " ");
//    System.out.println("Archivo="+correcto);
//      File archivo = new File(url.toURI());
      InputStream archivo = getClass().getResourceAsStream(nombre);
      ArrayList<String> contenido=Archivo.leerArchivo(archivo);
      for(String linea:contenido){
      areaTexto.append(linea+"\n");
}
} catch (Exception ex){
//    } catch (URISyntaxException ex) {
      System.out.println("Error de archivo");
      System.exit(-1);
    }
  }
 
  @SuppressWarnings("unchecked")
  // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
  private void initComponents() {

    panelCentro = new javax.swing.JScrollPane();
    areaTexto = new javax.swing.JTextArea();

    setLayout(new java.awt.BorderLayout());

    panelCentro.setBorder(javax.swing.BorderFactory.createLineBorder(getBackground(), 20));
    panelCentro.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
    panelCentro.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

    areaTexto.setColumns(20);
    areaTexto.setFont(new java.awt.Font("Courier New", 0, 24)); // NOI18N
    areaTexto.setRows(5);
    panelCentro.setViewportView(areaTexto);

    add(panelCentro, java.awt.BorderLayout.CENTER);
  }// </editor-fold>//GEN-END:initComponents


  // Variables declaration - do not modify//GEN-BEGIN:variables
  private javax.swing.JTextArea areaTexto;
  private javax.swing.JScrollPane panelCentro;
  // End of variables declaration//GEN-END:variables
}
