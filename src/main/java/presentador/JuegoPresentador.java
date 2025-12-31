package presentador;

import modelo.Jugador;
import vista.IVistaJuego;
import vista.VistaFinJuego;

public class JuegoPresentador {
    private IVistaJuego vista;
    private char[][] tablero;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador turnoActual;
    private String modalidad;
    private VistaFinJuego vistaFin;

    public JuegoPresentador(IVistaJuego vista, Jugador jugador1, Jugador jugador2, String modalidad) {
        this.vista = vista;
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.turnoActual = jugador1;
        this.modalidad = modalidad;
        this.tablero = new char[3][3];

        // Inicializar el tablero con espacios vacíos
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = ' ';
            }
        }
    }

    public void manejarMovimiento(int fila, int columna) {
    System.out.println("Intentando jugar en: " + fila + ", " + columna + " por " + turnoActual.getNombre());

    if (tablero[fila][columna] == ' ') {
        tablero[fila][columna] = turnoActual.getFicha();
        vista.mostrarTablero(tablero);

        if (verificarGanador(turnoActual.getFicha())) {
            System.out.println(turnoActual.getNombre() + " ha ganado.");
            mostrarVistaFin(turnoActual.getNombre() + " ganó!", obtenerPerdedor());
            return;
        } else if (esEmpate()) {
            System.out.println("El juego terminó en empate.");
            mostrarVistaFin("Empate", "Empate");
            return;
        }

        cambiarTurno();
    } else {
        System.out.println("Casilla ocupada, no se puede jugar aquí.");
    }
}


    private boolean verificarGanador(char simbolo) {
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] == simbolo && tablero[i][1] == simbolo && tablero[i][2] == simbolo) return true;
            if (tablero[0][i] == simbolo && tablero[1][i] == simbolo && tablero[2][i] == simbolo) return true;
        }
        if (tablero[0][0] == simbolo && tablero[1][1] == simbolo && tablero[2][2] == simbolo) return true;
        if (tablero[0][2] == simbolo && tablero[1][1] == simbolo && tablero[2][0] == simbolo) return true;
        return false;
    }

    private boolean esEmpate() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    private String obtenerPerdedor() {
        return turnoActual == jugador1 ? jugador2.getNombre() + " perdió" : jugador1.getNombre() + " perdió";
    }

    private void mostrarVistaFin(String estadoJugador1, String estadoJugador2) {
    vistaFin = new VistaFinJuego(jugador1.getNombre(), estadoJugador1, jugador2.getNombre(), estadoJugador2);
    vistaFin.agregarListenerReiniciar(e -> reiniciarJuego());
    vistaFin.agregarListenerMenuPrincipal(e -> volverAlMenu());
    vistaFin.setVisible(true);
}

   private void cambiarTurno() {
    turnoActual = (turnoActual == jugador1) ? jugador2 : jugador1;
    vista.actualizarTurno(turnoActual.getNombre());

    System.out.println("Turno cambiado a: " + turnoActual.getNombre());
    System.out.println("Modalidad actual: " + modalidad);

    if (modalidad.equals("JugadorVsComputadora") && turnoActual == jugador2) {
    System.out.println("Turno de la CPU, ejecutando movimiento...");
    realizarMovimientoCPU();
}

}


private void realizarMovimientoCPU() {
    System.out.println("La CPU está jugando...");

    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (tablero[i][j] == ' ') {
                System.out.println("CPU elige: fila " + i + ", columna " + j);
                manejarMovimiento(i, j);
                return;
            }
        }
    }
}

    private void reiniciarJuego() {
    if (vistaFin != null) {
        vistaFin.dispose();  
    }

    JuegoPresentador nuevoPresentador = new JuegoPresentador(vista, jugador1, jugador2, modalidad);
    vista.setPresentador(nuevoPresentador);
    vista.mostrarTablero(new char[3][3]);  
}

    private void volverAlMenu() {
        vista.cerrar();
        new vista.VistaInicio().setVisible(true);
    }
}
