package paneles;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.border.Border;

/**
 *
 * @author omarr
 */
public class PanelMezclado extends JTabbedPane {

  public PanelMezclado() {
    addComponentes();
  }

  private void addComponentes() {
    setBackground(Color.CYAN);
    Border borde = BorderFactory.createLineBorder(getBackground(), 30);
    setBorder(borde);
    setOpaque(true);
    addTab("Panel con Malla", getPanelConMalla());  // Espera un JPanel
    addTab("Panel con Border", getPanelConBorder());
    addTab("Mezcla de paneles", getMezclaPaneles());
  }

  public JPanel getMezclaPaneles() {
    JPanel panel = new JPanel();
    BorderLayout border=new BorderLayout();
    panel.setLayout(border);
    panel.setBackground(Color.ORANGE);
    JPanel panelNorte = new JPanel();
    panelNorte.add(new JButton("Aceptar"));
    panelNorte.add(new JButton("Cancelar"));
    panel.add(panelNorte,"North");
    panel.add(new JButton("Centro"));
    return panel;
  }

  public Component getPanelConBorder() {
    JPanel panelBorde = new JPanel();
    panelBorde.setBackground(Color.WHITE);
    BorderLayout layout = new BorderLayout();
    panelBorde.setLayout(layout);
    panelBorde.add(new JButton("Uno"), "North");
    panelBorde.add(new JButton("Otro Dos"), "South");
    panelBorde.add(new JButton("Dos"), "South");

    panelBorde.add(new JButton("Tres"), BorderLayout.EAST);
    panelBorde.add("West", new JButton("Cuatro"));
    panelBorde.add(new JButton("Cinco"), "Center");
    return panelBorde;
  }

  public JPanel getPanelConMalla() {
    JPanel panelMalla = new JPanel();
    // Por omision usa FlowLayout
    panelMalla.setBackground(Color.MAGENTA);
    GridLayout grid = new GridLayout(2, 2);
    panelMalla.setLayout(grid);

    panelMalla.add(new JButton("Hola"));
    panelMalla.add(new JButton("Mundo!"));
    panelMalla.add(new JButton("!Viva México ..."));
    panelMalla.add(new JButton("c...!"));

    return panelMalla;
  }

}