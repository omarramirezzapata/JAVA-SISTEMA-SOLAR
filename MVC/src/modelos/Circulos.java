/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.awt.Graphics;
import java.util.ArrayList;

/**
 *
 * @author omarramirez
 */
public class Circulos extends ArrayList<Circulo>
                      implements Dibujable{

  @Override
  public void dibujar(Graphics g) {
    for(Circulo circulo:this){
    circulo.dibujar(g);
  }
  }
  
}
