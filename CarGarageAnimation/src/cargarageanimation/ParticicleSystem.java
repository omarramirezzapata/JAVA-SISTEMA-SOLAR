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
import java.util.ArrayList;

class Particle {
    double x, y, size, alpha;
    double vy = -0.5;

    public Particle(double x, double y) {
        this.x = x;
        this.y = y;
        this.size = 5;
        this.alpha = 200;
    }

    public boolean update() {
        y += vy;
        size += 0.3;
        alpha -= 3;
        return alpha <= 0;
    }
}

public class ParticicleSystem {

    private ArrayList<Particle> particles = new ArrayList<>();

    public void emit(double x, double y) {
        particles.add(new Particle(x, y));
    }

    public void update() {
        particles.removeIf(Particle::update);
    }

    public void draw(Graphics2D g2) {
        for (Particle p : particles) {
            g2.setColor(new Color(120, 120, 120, (int)p.alpha));
            g2.fillOval((int)p.x, (int)p.y, (int)p.size, (int)p.size);
        }
    }
}

