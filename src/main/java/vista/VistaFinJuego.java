package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VistaFinJuego extends JFrame {
    private JLabel etiquetaJugador1;
    private JLabel etiquetaJugador2;
    private JLabel etiquetaResultado;
    private JButton btnReiniciar;
    private JButton btnMenuPrincipal;

    public VistaFinJuego(String nombreJugador1, String estadoJugador1, String nombreJugador2, String estadoJugador2) {
        setTitle("Fin del Juego");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Cambiado para cerrar solo esta ventana
        setLayout(new BorderLayout());

        // Panel central con los resultados
        JPanel panelResultados = new JPanel(new GridLayout(1, 3));

        etiquetaJugador1 = new JLabel("<html><center>" + nombreJugador1 + "<br>" + estadoJugador1 + "</center></html>", SwingConstants.CENTER);
        etiquetaJugador2 = new JLabel("<html><center>" + nombreJugador2 + "<br>" + estadoJugador2 + "</center></html>", SwingConstants.CENTER);
        etiquetaResultado = new JLabel("", SwingConstants.CENTER);
        etiquetaResultado.setFont(new Font("Arial", Font.BOLD, 16));

        panelResultados.add(etiquetaJugador1);
        panelResultados.add(etiquetaResultado);
        panelResultados.add(etiquetaJugador2);
        add(panelResultados, BorderLayout.CENTER);

        // Si es empate, mostramos "EMPATE" en el centro
        if (estadoJugador1.equals("Empate") && estadoJugador2.equals("Empate")) {
            etiquetaResultado.setText("EMPATE");
        }

        // Panel inferior con botones
        JPanel panelBotones = new JPanel();
        btnReiniciar = new JButton("Reiniciar Juego");
        btnMenuPrincipal = new JButton("Menú Principal");
        panelBotones.add(btnReiniciar);
        panelBotones.add(btnMenuPrincipal);
        add(panelBotones, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    public void agregarListenerReiniciar(ActionListener listener) {
        btnReiniciar.addActionListener(listener);
    }

    public void agregarListenerMenuPrincipal(ActionListener listener) {
        btnMenuPrincipal.addActionListener(e -> {
            listener.actionPerformed(e);
            this.dispose(); // Cierra la ventana de fin del juego
        });
    }
}