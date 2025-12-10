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

public class Garage {

    private int x = 40;
    private int y = 150;
    private int w = 180;
    private int h = 200;
    public int doorHeight = 140;

    public boolean opening = false;

    public void update() {
        if (opening && doorHeight > 0) {
            doorHeight -= 3;
        }
    }

    public void draw(Graphics2D g2) {
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(x, y, w, h);

        g2.setColor(Color.BLACK);
        g2.fillRect(x + 10, y + 20, w - 20, doorHeight);
    }

    public boolean isOpen() {
        return doorHeight <= 0;
    }
}

