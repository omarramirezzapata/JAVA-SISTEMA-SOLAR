package ventanarueda;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

/**
 *
 * @author omarramirez
 */

public class PanelRueda extends JPanel {

    private int radio = 0;
    private int rayos = 0;

    public PanelRueda() {
        leerDatos(); 
        setBackground(Color.WHITE);
    }

    private void leerDatos() {
        try {
            File archivo = new File("src/datos/examen.txt");
            Scanner sc = new Scanner(archivo);
            if (sc.hasNextInt()) radio = sc.nextInt();
            if (sc.hasNextInt()) rayos = sc.nextInt();
            sc.close();
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (radio <= 0 || rayos <= 0) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2));

        int centroX = getWidth() / 2;
        int centroY = getHeight() / 2;
        
        g2.drawOval(centroX - radio, centroY - radio, 2 * radio, 2 * radio);

        for (int i = 0; i < rayos; i++) {
            double angulo = 2 * Math.PI * i / rayos;
            int xFinal = (int) (centroX + radio * Math.cos(angulo));
            int yFinal = (int) (centroY + radio * Math.sin(angulo));
            g2.drawLine(centroX, centroY, xFinal, yFinal);
        }
        
        g2.fillOval(centroX - 5, centroY - 5, 10, 10);
    }
}
