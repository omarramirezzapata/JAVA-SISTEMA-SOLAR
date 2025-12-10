package ventanapersona;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author omarramirez
 */

public class VentanaPersona extends JFrame {

    public VentanaPersona() {
        setTitle("Datos de Persona");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JPanel panelSuperior = new JPanel();
        panelSuperior.add(new JLabel("Rafael García"));
        add(panelSuperior, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel(new GridLayout(5, 2, 5, 5));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelCentral.add(new JLabel("Nombre:"));
        panelCentral.add(new JTextField());

        panelCentral.add(new JLabel("Apellido 1:"));
        panelCentral.add(new JTextField());

        panelCentral.add(new JLabel("Apellido 2:"));
        panelCentral.add(new JTextField());

        panelCentral.add(new JLabel("Dirección:"));
        panelCentral.add(new JTextField());

        panelCentral.add(new JLabel("Teléfono:"));
        panelCentral.add(new JTextField());

        add(panelCentral, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new GridLayout(2, 3, 5, 5));
        panelInferior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelInferior.add(new JButton("Ver Datos"));
        panelInferior.add(new JButton("Modificar Datos"));
        panelInferior.add(new JButton("Añadir Persona"));
        panelInferior.add(new JButton("Quitar Persona"));
        panelInferior.add(new JButton("Guardar Fichero"));
        panelInferior.add(new JButton("Borrar Cuadros"));

        add(panelInferior, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaPersona().setVisible(true);
        });
    }
}

