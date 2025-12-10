package animacion;

import javax.swing.*;
import java.awt.*;

public class PanelControles extends JPanel {

    public PanelControles(Lienzo lienzo) {
        setLayout(new FlowLayout());

        JButton btnIniciar = new JButton("Iniciar");
        JButton btnPausar = new JButton("Pausar");
        JButton btnReiniciar = new JButton("Reiniciar");

        JSlider sliderVelocidad = new JSlider(1, 10, 1);
        sliderVelocidad.setPreferredSize(new Dimension(200, 40));
        sliderVelocidad.setMajorTickSpacing(2);
        sliderVelocidad.setMinorTickSpacing(1);
        sliderVelocidad.setPaintTicks(true);
        sliderVelocidad.setPaintLabels(true);

        btnIniciar.addActionListener(e -> lienzo.iniciar());
        btnPausar.addActionListener(e -> lienzo.pausar());
        btnReiniciar.addActionListener(e -> lienzo.reiniciar());

        sliderVelocidad.addChangeListener(e -> {
            lienzo.setVelocidad(sliderVelocidad.getValue());
        });

        add(btnIniciar);
        add(btnPausar); 
        add(btnReiniciar);
        add(new JLabel("Velocidad:"));
        add(sliderVelocidad);
    }
}
