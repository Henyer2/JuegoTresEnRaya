package modelo;

public class Tablero {
    private char[][] celdas;
    private static final int TAMANO = 3;

    public Tablero() {
        celdas = new char[TAMANO][TAMANO];
        inicializarTablero();
    }

    private void inicializarTablero() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                celdas[i][j] = ' '; // Espacio vacío para indicar que está libre
            }
        }
    }

    public boolean colocarFicha(int fila, int columna, char ficha) {
        if (fila >= 0 && fila < TAMANO && columna >= 0 && columna < TAMANO && celdas[fila][columna] == ' ') {
            celdas[fila][columna] = ficha;
            return true;
        }
        return false;
    }

    public boolean verificarGanador(char ficha) {
        // Verifica filas, columnas y diagonales
        for (int i = 0; i < TAMANO; i++) {
            if ((celdas[i][0] == ficha && celdas[i][1] == ficha && celdas[i][2] == ficha) || 
                (celdas[0][i] == ficha && celdas[1][i] == ficha && celdas[2][i] == ficha)) {
                return true;
            }
        }
        return (celdas[0][0] == ficha && celdas[1][1] == ficha && celdas[2][2] == ficha) ||
               (celdas[0][2] == ficha && celdas[1][1] == ficha && celdas[2][0] == ficha);
    }

    public boolean estaLleno() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (celdas[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public char[][] getCeldas() {
        return celdas;
    }
}
