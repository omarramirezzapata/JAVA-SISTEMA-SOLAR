/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cargarageanimation;

/**
 *
 * @author omarramirez
 */
import java.awt.*;

public class Renderer {

    public void drawBackground(Graphics2D g2) {
        g2.setColor(new Color(220, 220, 220));
        g2.fillRect(0, 0, 1200, 600);

        g2.setColor(Color.GRAY);
        g2.fillRect(0, 350, 1200, 200);
    }
}
