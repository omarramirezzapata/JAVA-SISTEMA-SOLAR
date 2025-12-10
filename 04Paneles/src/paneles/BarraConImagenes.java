package paneles;

import java.awt.event.InputEvent;
import javax.swing.ImageIcon;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;

/**
 *
 * @author omarr
 */
public class BarraConImagenes extends JMenuBar{
    
    public BarraConImagenes(){
        addMenus();
    }

    private void addMenus() {
      JMenu menuArchivo = new JMenu("Archivo");
      JMenu menuEditar = new JMenu("Editar");
      add(menuArchivo);
      add(menuEditar);
      //Configurar menu Archivo
      JMenuItem opcionAbrir = new JMenuItem();
      opcionAbrir.setMnemonic('A');
      KeyStroke tecla = KeyStroke.getKeyStroke('A', InputEvent.CTRL_DOWN_MASK);
      opcionAbrir.setAccelerator(tecla);
      String p = "/imagenes/paste-icon.png";
      ImageIcon imagen = new ImageIcon(this.getClass().getResource(p));
      opcionAbrir.setIcon(imagen);
      menuArchivo.add(opcionAbrir);
      

    }

}