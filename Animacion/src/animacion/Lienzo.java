package animacion;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Lienzo extends JPanel implements MouseWheelListener, KeyListener {

    private double angulo = 0;
    private double velocidad = 1;

    private int radioBase = 200;
    private double zoom = 1.0;

    private boolean modoElipse = false; 
    private boolean modo3D = true;

    private Timer timer;

    private ArrayList<Point> trayectoria = new ArrayList<>();

    public Lienzo() {
        timer = new Timer(16, e -> actualizar());
        timer.start();

        addMouseWheelListener(this);
        setFocusable(true);
        addKeyListener(this);
    }

    private void actualizar() {
        angulo += velocidad;
        if (angulo >= 360) angulo = 0;

        repaint();
    }

    public void iniciar() {
        if (!timer.isRunning()) timer.start();
    }

    public void pausar() {
        if (timer.isRunning()) timer.stop();
    }

    public void reiniciar() {
        angulo = 0;
        trayectoria.clear();
        repaint();
    }

    public void setVelocidad(double v) {
        this.velocidad = v;
    }

    private void dibujarPlano(Graphics2D g, int cx, int cy) {
        g.setColor(Color.GRAY);
        g.setStroke(new BasicStroke(1));

        for (int i = -1000; i <= 1000; i += 50) {
            g.drawLine(-1000, i, 1000, i); 
            g.drawLine(i, -1000, i, 1000);
        }

        g.setStroke(new BasicStroke(2));
        g.setColor(Color.RED);
        g.drawLine(-1000, cy, 1000, cy); 
        g.drawLine(cx, -1000, cx, 1000);
    }

    private Color colorPorCuadrante(double rad) {
        double dx = Math.cos(rad);
        double dy = Math.sin(rad);

        if (dx >= 0 && dy >= 0) return Color.GREEN;
        if (dx < 0 && dy >= 0) return Color.BLUE;
        if (dx < 0 && dy < 0) return Color.RED;
        return Color.ORANGE;
    }

    @Override
    protected void paintComponent(Graphics gg) {
        super.paintComponent(gg);

        Graphics2D g = (Graphics2D) gg;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int centroX = getWidth() / 2;
        int centroY = getHeight() / 2;

        g.translate(centroX, centroY);

        dibujarPlano(g, 0, 0);

        double rad = Math.toRadians(angulo);

        int radioY = modoElipse ? (int)(radioBase * 0.6) : radioBase;

        double x = radioBase * Math.cos(rad) * zoom;
        double y = radioY * Math.sin(rad) * zoom;

        trayectoria.add(new Point((int)x, (int)y));

        g.setColor(new Color(0, 0, 0, 60));
        for (Point p : trayectoria) {
            g.fillOval(p.x - 2, p.y - 2, 4, 4);
        }

        Color color = colorPorCuadrante(rad);

        int size = modo3D ? (int)(30 + 20 * Math.sin(rad)) : 30;

        g.setColor(color);
        g.fillOval((int)x - size/2, (int)y - size/2, size, size);

        g.setColor(Color.BLACK);
        g.drawString("Ángulo: " + (int)angulo + "°", -centroX + 20, -centroY + 20);
        g.drawString("x = " + (int)x, -centroX + 20, -centroY + 40);
        g.drawString("y = " + (int)y, -centroX + 20, -centroY + 60);
    }

    // ==================== INTERACTIVIDAD ====================

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        zoom += -e.getPreciseWheelRotation() * 0.1;
        if (zoom < 0.2) zoom = 0.2;
        if (zoom > 3) zoom = 3;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch(e.getKeyCode()) {
            case KeyEvent.VK_UP -> radioBase += 10;
            case KeyEvent.VK_DOWN -> radioBase -= 10;
            case KeyEvent.VK_LEFT -> velocidad -= 1;
            case KeyEvent.VK_RIGHT -> velocidad += 1;
            case KeyEvent.VK_E -> modoElipse = !modoElipse;
            case KeyEvent.VK_3 -> modo3D = !modo3D;
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}
