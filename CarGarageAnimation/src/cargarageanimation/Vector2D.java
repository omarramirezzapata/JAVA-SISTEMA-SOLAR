/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cargarageanimation;

/**
 *
 * @author omarramirez
 */
public class Vector2D {
    public double x, y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Vector2D() { this(0, 0); }

    public Vector2D add(Vector2D v) { return new Vector2D(x + v.x, y + v.y); }

    public Vector2D subtract(Vector2D v) { return new Vector2D(x - v.x, y - v.y); }

    public Vector2D scale(double s) { return new Vector2D(x * s, y * s); }

    public double length() { return Math.sqrt(x * x + y * y); }
}
