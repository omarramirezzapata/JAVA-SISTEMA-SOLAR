package eventoteclado;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import static java.awt.event.KeyEvent.VK_A;
import static java.awt.event.KeyEvent.VK_C;
import static java.awt.event.KeyEvent.VK_D;
import static java.awt.event.KeyEvent.VK_G;
import static java.awt.event.KeyEvent.VK_S;
import static java.awt.event.KeyEvent.VK_W;
import modelos.Circulo;
import vistas.PanelCirculo;

public class OyenteTeclado extends KeyAdapter {

    private Circulo circulo;
    private PanelCirculo panel;

    public OyenteTeclado(Circulo circulo, PanelCirculo panel) {
        this.circulo = circulo;
        this.panel = panel;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int valor = e.getKeyCode();

        switch (valor) {
            case VK_W, KeyEvent.VK_UP -> {         // ARRIBA
              circulo.y -= 5;
        }
            case VK_S, KeyEvent.VK_DOWN ->  {      // ABAJO
              circulo.y += 5;
            }
            case VK_A, KeyEvent.VK_LEFT -> {       // IZQUIERDA
              if(circulo.x-circulo.getRadio()-5>0)
              circulo.x -= 5;
        }
            case VK_D, KeyEvent.VK_RIGHT ->  {     // DERECHA
              if(circulo.x+circulo.getRadio() +5 <= panel.getWidth())
              circulo.x += 5;
            }
            case VK_G -> {
              circulo.setRadio(circulo.getRadio() + 5);
            }
            case VK_C -> {
              if(circulo.getRadio() - 5 > 0)
              circulo.setRadio(circulo.getRadio() - 5);
            }
        }

        panel.repaint();
    }
    @Override
    public void keyReleased(KeyEvent e) {
    }

}
