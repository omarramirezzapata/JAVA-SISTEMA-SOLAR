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
import java.awt.geom.AffineTransform;
import javax.sound.sampled.*;
import java.io.File;

public class Car {

    private Vector2D position;
    private int nextIndex;
    private double angleRad;

    private double speedPxPerSec = 0.0;
    private static final double PIXEL_TO_METER = 0.05;

    private final ParticicleSystem smoke = new ParticicleSystem();
    private Clip engineSound;

    public Car(Vector2D startPos, int nextIndex) {
        this.position = new Vector2D(startPos.x, startPos.y);
        this.nextIndex = nextIndex;
        this.angleRad = 0;
        loadSound();
    }

    private void loadSound() {
        try {
            engineSound = AudioSystem.getClip();
            engineSound.open(AudioSystem.getAudioInputStream(new File("motor.wav")));
        } catch (Exception ignored) {
            System.out.println("⚠ No se pudo cargar motor.wav (opcional)");
        }
    }

    private void playSound() {
        if (engineSound == null) return;
        engineSound.setFramePosition(0);
        engineSound.start();
    }

    public void reset(Vector2D startPos, int nextIndex) {
        this.position = new Vector2D(startPos.x, startPos.y);
        this.nextIndex = nextIndex;
        this.angleRad = 0;
        this.speedPxPerSec = 0;
    }

    public void setSpeedPxPerSec(double value) {
        this.speedPxPerSec = Math.max(0, value);
        if (value > 0) playSound();
    }

    public void changeSpeed(double delta) {
        this.speedPxPerSec = Math.max(0, this.speedPxPerSec + delta);
        if (delta > 0) playSound();
    }

    public double getSpeedKmh() {
        return (speedPxPerSec * PIXEL_TO_METER) * 3.6;
    }

    public int getCurrentPathIndex() { return nextIndex; }

    public void update(double dt, TrackPath track) {
        if (speedPxPerSec <= 0) return;

        smoke.emit(position.x - 20, position.y + 20);
        smoke.update();

        double distanceToMove = speedPxPerSec * dt;

        while (distanceToMove > 0) {
            Vector2D target = track.getPoint(nextIndex);
            Vector2D diff = target.subtract(position);
            double distToTarget = diff.length();

            if (distToTarget < 0.001) {
                nextIndex = track.getNextIndex(nextIndex);
                continue;
            }

            if (distanceToMove < distToTarget) {
                double ratio = distanceToMove / distToTarget;
                position = position.add(diff.scale(ratio));
                distanceToMove = 0;
            } else {
                position = new Vector2D(target.x, target.y);
                distanceToMove -= distToTarget;
                nextIndex = track.getNextIndex(nextIndex);
            }

            double desired = Math.atan2(diff.y, diff.x);

            while (desired - angleRad > Math.PI) angleRad += 2 * Math.PI;
            while (desired - angleRad < -Math.PI) angleRad -= 2 * Math.PI;

            double maxTurn = Math.toRadians(90);
            double diffAngle = desired - angleRad;

            if (diffAngle > maxTurn) diffAngle = maxTurn;
            if (diffAngle < -maxTurn) diffAngle = -maxTurn;

            angleRad += diffAngle * 0.15;
        }
    }

    public void draw(Graphics2D g2, boolean nightMode) {
        smoke.draw(g2);

        AffineTransform old = g2.getTransform();
        g2.translate(position.x, position.y);
        g2.rotate(angleRad);

        int w = 70, h = 40;

        // CARRO
        g2.setColor(new Color(200, 40, 40));
        g2.fillRoundRect(-w/2, -h/2, w, h, 16, 16);

        // VENTANA
        g2.setColor(new Color(130, 210, 255));
        g2.fillRoundRect(-w/4, -h/4, w/3, h/2, 10, 10);

        // FAROS (solo si nocheMode == true)
        if (nightMode) {
            g2.setColor(new Color(255, 255, 180, 180));
            Polygon beam = new Polygon();
            beam.addPoint(w/2, -10);
            beam.addPoint(w/2 + 120, -60);
            beam.addPoint(w/2 + 120, 60);
            beam.addPoint(w/2, 10);
            g2.fillPolygon(beam);
        }

        // RUEDAS
        drawWheel(g2, -w/3, h/2 - 10);
        drawWheel(g2, w/3 - 20, h/2 - 10);

        g2.setTransform(old);
    }

    private void drawWheel(Graphics2D g2, int x, int y) {
        g2.setColor(Color.BLACK);
        g2.fillOval(x, y, 22, 22);
        g2.setColor(Color.LIGHT_GRAY);
        g2.fillOval(x + 6, y + 6, 10, 10);
    }
}
