package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import presentador.JuegoPresentador;
import modelo.Jugador;

public class JuegoVista extends JFrame implements IVistaJuego {
    private JButton[][] botones;
    private JLabel etiquetaTurno;
    private JuegoPresentador presentador;
    private String modalidad;

    public JuegoVista(String modalidad) {
        this.modalidad = modalidad;
        setTitle("Tres en Raya");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null); 

        etiquetaTurno = new JLabel("Turno: ", SwingConstants.CENTER);
        etiquetaTurno.setFont(new Font("Arial", Font.BOLD, 16));
        add(etiquetaTurno, BorderLayout.NORTH);

        JPanel panelTablero = new JPanel(new GridLayout(3, 3));
        botones = new JButton[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j] = new JButton(" ");
                botones[i][j].setFont(new Font("Arial", Font.BOLD, 40));
                botones[i][j].setFocusPainted(false);
                final int fila = i, columna = j;
                botones[i][j].addActionListener(e -> presentador.manejarMovimiento(fila, columna));
                panelTablero.add(botones[i][j]);
            }
        }
        add(panelTablero, BorderLayout.CENTER);

        Jugador jugador1 = new Jugador("Jugador 1", 'X');
        Jugador jugador2 = modalidad.equals("JugadorVsComputadora") 
                            ? new Jugador("Computadora", 'O') 
                            : new Jugador("Jugador 2", 'O');

        presentador = new JuegoPresentador(this, jugador1, jugador2, modalidad);
    }

    @Override
    public void mostrarTablero(char[][] tablero) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j].setText(String.valueOf(tablero[i][j]));
            }
        }
    }
    
     // Implementación del método setPresentador
    @Override
    public void setPresentador(JuegoPresentador presentador) {
        this.presentador = presentador;
    }

    @Override
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    @Override
    public void actualizarTurno(String nombreJugador) {
        etiquetaTurno.setText("Turno: " + nombreJugador);
    }

   @Override
public void cerrar() {
    this.dispose(); 
}

}
