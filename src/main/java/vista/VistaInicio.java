package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import presentador.JuegoPresentador;
import modelo.Jugador;

public class VistaInicio extends JFrame {
    private JRadioButton btnJugadorVsJugador;
    private JRadioButton btnJugadorVsComputadora;
    private JButton btnIniciar;
    private JButton btnSalir;
    private ButtonGroup grupoModos;
    private String modalidadSeleccionada;

    public VistaInicio() {
        setTitle("Tres en Raya - Inicio");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel central con opciones de modalidad
        JPanel panelOpciones = new JPanel(new GridLayout(3, 1));
        btnJugadorVsJugador = new JRadioButton("Jugar con otro jugador");
        btnJugadorVsComputadora = new JRadioButton("Jugar contra la computadora");
        grupoModos = new ButtonGroup();
        grupoModos.add(btnJugadorVsJugador);
        grupoModos.add(btnJugadorVsComputadora);
        panelOpciones.add(btnJugadorVsJugador);
        panelOpciones.add(btnJugadorVsComputadora);
        add(panelOpciones, BorderLayout.CENTER);

        // Panel inferior con botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 2));
        btnIniciar = new JButton("Iniciar Juego");
        btnIniciar.setEnabled(false);
        btnSalir = new JButton("Salir del Juego");
        panelBotones.add(btnIniciar);
        panelBotones.add(btnSalir);
        add(panelBotones, BorderLayout.SOUTH);

        // Listeners para seleccionar modalidad
        ActionListener modalidadListener = e -> {
            if (btnJugadorVsJugador.isSelected()) {
                modalidadSeleccionada = "JugadorVsJugador";
            } else if (btnJugadorVsComputadora.isSelected()) {
                modalidadSeleccionada = "JugadorVsComputadora";
            }
            btnIniciar.setEnabled(true);
        };
        btnJugadorVsJugador.addActionListener(modalidadListener);
        btnJugadorVsComputadora.addActionListener(modalidadListener);

        // Listener para iniciar el juego
        btnIniciar.addActionListener(e -> iniciarJuego());

        // Listener para salir del juego
        btnSalir.addActionListener(e -> System.exit(0));

        setLocationRelativeTo(null);
    }

    private void iniciarJuego() {
        dispose(); // Cierra la ventana actual

        JuegoVista juegoVista = new JuegoVista(modalidadSeleccionada);
        juegoVista.setVisible(true);
    }
}
