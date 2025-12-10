package componentes;

import java.awt.Color;
import javax.swing.*;

public class PanelComponentes extends JPanel {
    
    public PanelComponentes(){
        Color miColor = new Color(30,255,100);
        this.setBackground(miColor);
        this.setLayout(null);    // No usare un Layout
        
        JButton boton = new JButton();                //<== Creacion
        boton.setText("OK");          //<== Ajuste
        boton.setLocation(100,100);
        boton.setSize(70,30);
        
        JLabel etiqueta = new JLabel();               //X==
        etiqueta.setText("¿CUAL ES TU NOMBRE?");      //X==
        etiqueta.setBounds(100,200,200,30);
        
        JTextField campo = new JTextField();          //X== Creacion
        campo.setColumns(30);                         //== Ajuste
        
        JTextArea area = new JTextArea();
        area.setColumns(40);
        area.setRows(10);
        
        this.add(etiqueta); 
        add(campo);
        add(boton);                                   // <== Adiciona al panel
        add(area);
   
        
        // System.out.println("Layout ="+getLayout().getClass().getName());
        // System.out.println("Boton ="+boton.getClass().getName());
    }
}