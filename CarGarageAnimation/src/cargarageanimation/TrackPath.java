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
import java.util.List;

public class TrackPath {

    private final List<Vector2D> points = new ArrayList<>();

    private final int ROAD_WIDTH = 60; // ancho de carretera

    public TrackPath() {
        points.add(new Vector2D(160, 310));
        points.add(new Vector2D(240, 310));
        points.add(new Vector2D(340, 285));
        points.add(new Vector2D(460, 260));
        points.add(new Vector2D(580, 260));
        points.add(new Vector2D(700, 300));
        points.add(new Vector2D(760, 360));
        points.add(new Vector2D(680, 420));
        points.add(new Vector2D(520, 445));
        points.add(new Vector2D(360, 430));
        points.add(new Vector2D(260, 380));
        points.add(new Vector2D(200, 330));
        points.add(new Vector2D(160, 310)); // cerrar loop
    }

    public Vector2D getPoint(int index) { return points.get(index); }

    public int getNextIndex(int index) { return (index + 1) % points.size(); }

    public int getPointCount() { return points.size(); }

    public Vector2D getStartPosition() { return points.get(0); }

    public int getStartNextIndex() { return 1; }

    // Dibuja carretera sólida con ancho consistente
    public void draw(Graphics2D g2) {
        g2.setColor(new Color(50, 50, 50));
        g2.setStroke(new BasicStroke(ROAD_WIDTH, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        int n = points.size();
        int[] xs = new int[n];
        int[] ys = new int[n];

        for (int i = 0; i < n; i++) {
            xs[i] = (int) points.get(i).x;
            ys[i] = (int) points.get(i).y;
        }

        g2.drawPolyline(xs, ys, n);

        // línea central técnica
        g2.setColor(new Color(200, 200, 200));
        g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                0, new float[]{12f, 12f}, 0));
        g2.drawPolyline(xs, ys, n);
    }
}
