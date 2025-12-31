package modelo;

public class Juego {
    private Tablero tablero;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador turnoActual;

    public Juego(Jugador jugador1, Jugador jugador2) {
        this.tablero = new Tablero();
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.turnoActual = jugador1; // Inicia el primer jugador
    }

    public boolean realizarMovimiento(int fila, int columna) {
        if (tablero.colocarFicha(fila, columna, turnoActual.getFicha())) {
            return true;
        }
        return false;
    }

    public boolean hayGanador() {
        return tablero.verificarGanador(turnoActual.getFicha());
    }

    public boolean esEmpate() {
        return tablero.estaLleno() && !hayGanador();
    }

    public void cambiarTurno() {
        turnoActual = (turnoActual == jugador1) ? jugador2 : jugador1;
    }

    public Jugador getTurnoActual() {
        return turnoActual;
    }

    public Tablero getTablero() {
        return tablero;
    }
}
