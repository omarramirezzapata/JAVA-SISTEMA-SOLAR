package menus;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

/**
 *
 * @author Omar Ramirez
 */
public class BarraMenu extends JMenuBar {
  
    public BarraMenu(){
        addMenus();
    }

    private void addMenus() {
        JMenu menuArchivo = new JMenu("Archivo");
        menuArchivo.setMnemonic('A');
            
        JMenu menuEditar = new JMenu("Editar");
        menuEditar.setMnemonic('d');
        add(menuArchivo);
        add(menuEditar);
        
        JMenuItem opcionAbrir = new JMenuItem("Abrir Archivo");
        JMenuItem opcionGuardar = new JMenuItem("Guardar");
        menuArchivo.add(opcionAbrir);
        menuArchivo.add(opcionGuardar);
        
        JMenu menuInterior = new JMenu("Opciones");
        menuInterior.add(new JMenuItem("Opcion 1"));
        menuInterior.add(new JMenuItem("Opcion 2"));
        menuArchivo.add(menuInterior);
        
        menuArchivo.addSeparator();
        
        menuArchivo.add(new JMenuItem("Salir"));
        
        // Opciones del menu editar
        
        menuEditar.add(new JMenuItem("Cortar"));
        menuEditar.add(new JMenuItem("Copiar"));
        menuEditar.add(new JMenuItem("Pegar"));
        
   
    }

}