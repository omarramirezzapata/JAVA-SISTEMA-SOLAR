package juegosnake;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class PanelSnake extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.BLACK);

        int tamaño = 20; 
        int xInicio = 50;
        int yInicio = 50;

        for (int i = 0; i < 13; i++) { 
            dibujarCuadro(g, xInicio + i * tamaño, yInicio, tamaño);
        }

        for (int j = 1; j < 6; j++) { 
            dibujarCuadro(g, xInicio, yInicio + j * tamaño, tamaño);
        }

        for (int i = 0; i < 7; i++) {
            dibujarCuadro(g, xInicio + i * tamaño, yInicio + 5 * tamaño, tamaño);
        }
        
        g.setColor(Color.GRAY);
        g.fillRect(xInicio + 18 * tamaño, yInicio + 3 * tamaño, tamaño, tamaño);
        g.setColor(Color.BLACK);
        g.drawRect(xInicio + 18 * tamaño, yInicio + 3 * tamaño, tamaño, tamaño);
    }

    private void dibujarCuadro(Graphics g, int x, int y, int tamaño) {
        g.setColor(Color.GRAY); 
        g.fillRect(x, y, tamaño, tamaño);
        g.setColor(Color.BLACK); 
        g.drawRect(x, y, tamaño, tamaño);
    }
}
