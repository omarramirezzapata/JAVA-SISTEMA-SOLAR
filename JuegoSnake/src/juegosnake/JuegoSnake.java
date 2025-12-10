package juegosnake;

import javax.swing.JFrame;

public class JuegoSnake {

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Juego Snake - Figura 1");
        PanelSnake panel = new PanelSnake();

        ventana.add(panel);
        ventana.setSize(500, 300);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null); // Centrar ventana
        ventana.setVisible(true);
    }
}
