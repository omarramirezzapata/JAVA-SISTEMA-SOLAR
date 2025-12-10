package animacion;

import javax.swing.*;
import java.awt.*;

public class Animacion {

    public static void main(String[] args) {

        JFrame ventana = new JFrame("GRAFICACIÓN — PELOTA");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(900, 900);
        ventana.setBackground(Color.CYAN);
        ventana.setLayout(new BorderLayout());

        Lienzo lienzo = new Lienzo();
        PanelControles controles = new PanelControles(lienzo);

        ventana.add(lienzo, BorderLayout.CENTER);
        ventana.add(controles, BorderLayout.SOUTH);

        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}
