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
import javax.swing.*;

public class Game extends JPanel implements Runnable {

    private Thread thread;
    private boolean running = false;

    private Car car = new Car();
    private Garage garage = new Garage();
    private Renderer renderer = new Renderer();

    public Game() {
        setPreferredSize(new Dimension(1200, 600));
        setFocusable(true);

        addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent e) {
                if (e.getKeyCode() == e.VK_SPACE) {
                    garage.opening = true;
                }
            }
        });
    }

    public void start() {
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    @Override
    public void run() {
        long lastTime = System.nanoTime();
        double ns = 1000000000.0 / 60;

        while (running) {
            long now = System.nanoTime();
            if (now - lastTime >= ns) {
                update();
                repaint();
                lastTime = now;
            }
        }
    }

    private void update() {
        garage.update();

        if (garage.isOpen()) {
            car.update();
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        renderer.drawBackground(g2);
        garage.draw(g2);
        car.draw(g2);
    }
}
