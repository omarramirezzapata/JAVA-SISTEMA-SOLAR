/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cargarageanimation;

/**
 *
 * @author omarramirez
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;


public class SimulationPanel extends JPanel implements ActionListener {

    private final TrackPath track;
    private final Car car;
    private final Timer timer;

    private boolean running = false;
    private boolean paused = false;
    private boolean nightMode = false;

    private int lastPointIndex = 0;
    private int lapCount = 0;

    private final JLabel speedLabel;
    private final JLabel lapLabel;

    public SimulationPanel(JLabel speedLabel, JLabel lapLabel) {
        this.speedLabel = speedLabel;
        this.lapLabel = lapLabel;

        setPreferredSize(new Dimension(1100, 600));

        track = new TrackPath();
        car = new Car(track.getStartPosition(), track.getStartNextIndex());

        timer = new Timer(16, this);
        timer.start();

        setFocusable(true);
    }

    public void startSimulation() {
        running = true;
        paused = false;
        if (car.getSpeedKmh() < 1)
            car.setSpeedPxPerSec(150);
    }

    public void pauseSimulation() { paused = true; }

    public void resetSimulation() {
        car.reset(track.getStartPosition(), track.getStartNextIndex());
        running = false;
        paused = false;
        lapCount = 0;
        lapLabel.setText("Vueltas: 0");
        repaint();
    }

    public void increaseSpeed() {
        car.changeSpeed(40);
        updateSpeedLabel();
    }

    public void decreaseSpeed() {
        car.changeSpeed(-40);
        updateSpeedLabel();
    }

    public void toggleNightMode() {
        nightMode = !nightMode;
    }

    private void updateSpeedLabel() {
        speedLabel.setText(String.format("Velocidad: %.1f km/h", car.getSpeedKmh()));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running && !paused) {
            car.update(0.016, track);

            int idx = car.getCurrentPathIndex();
            if (idx == 0 && lastPointIndex != 0) {
                lapCount++;
                lapLabel.setText("Vueltas: " + lapCount);
            }
            lastPointIndex = idx;

            updateSpeedLabel();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        if (nightMode)
            drawNightBackground(g2);
        else
            drawDayBackground(g2);

        drawGarage(g2);
        track.draw(g2);
        car.draw(g2, nightMode);

        drawMiniMap(g2);
    }

    private void drawDayBackground(Graphics2D g2) {
        g2.setColor(new Color(240, 240, 240));
        g2.fillRect(0, 0, getWidth(), getHeight());
    }

    private void drawNightBackground(Graphics2D g2) {
        g2.setColor(new Color(20, 20, 35));
        g2.fillRect(0, 0, getWidth(), getHeight());
    }

    private void drawGarage(Graphics2D g2) {
        int gx = 90, gy = 260, gw = 140, gh = 130;
        g2.setColor(new Color(90, 90, 90));
        g2.fillRect(gx, gy, gw, gh);
        g2.setColor(Color.BLACK);
        g2.fillRect(gx + 15, gy + 10, gw - 30, gh - 20);
    }

    private void drawMiniMap(Graphics2D g2) {
        int mx = 850, my = 20;

        g2.setColor(new Color(0, 0, 0, 100));
        g2.fillRoundRect(mx - 10, my - 10, 230, 230, 20, 20);

        g2.setColor(Color.WHITE);
        g2.drawString("Minimapa", mx + 70, my - 15);

        g2.translate(mx, my);
        g2.scale(0.25, 0.25);

        // Pista
        track.draw(g2);

        // Carro (punto en minimapa)
        g2.setColor(Color.RED);
        g2.fillOval((int)car.position.x - 10, (int)car.position.y - 10, 20, 20);

        g2.setTransform(new AffineTransform());
    }
}
