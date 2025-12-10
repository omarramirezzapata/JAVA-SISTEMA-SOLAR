/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cargarageanimation;

/**
 *
 * @author omarramirez
 */
import javax.swing.*;
import java.awt.*;

public class CarGarageAnimation {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Simulación Profesional – Carro, Garaje y Pista");

            JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));

            JButton btnStart = new JButton("▶ Iniciar");
            JButton btnPause = new JButton("⏸ Pausa");
            JButton btnFaster = new JButton("⏩ +Velocidad");
            JButton btnSlower = new JButton("⏪ -Velocidad");
            JButton btnReset = new JButton("🔄 Reiniciar");
            JButton btnNight = new JButton("🌙 Modo noche");

            JLabel speedLabel = new JLabel("Velocidad: 0.0 km/h");
            JLabel lapLabel = new JLabel("Vueltas: 0");

            SimulationPanel sim = new SimulationPanel(speedLabel, lapLabel);

            btnStart.addActionListener(e -> sim.startSimulation());
            btnPause.addActionListener(e -> sim.pauseSimulation());
            btnFaster.addActionListener(e -> sim.increaseSpeed());
            btnSlower.addActionListener(e -> sim.decreaseSpeed());
            btnReset.addActionListener(e -> sim.resetSimulation());
            btnNight.addActionListener(e -> sim.toggleNightMode());

            topBar.add(btnStart);
            topBar.add(btnPause);
            topBar.add(btnFaster);
            topBar.add(btnSlower);
            topBar.add(btnReset);
            topBar.add(btnNight);
            topBar.add(Box.createHorizontalStrut(30));
            topBar.add(speedLabel);
            topBar.add(Box.createHorizontalStrut(20));
            topBar.add(lapLabel);

            frame.setLayout(new BorderLayout());
            frame.add(topBar, BorderLayout.NORTH);
            frame.add(sim, BorderLayout.CENTER);

            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
