package vista;

public interface IVistaJuego {
    void mostrarTablero(char[][] tablero);
    void mostrarMensaje(String mensaje);
    void actualizarTurno(String nombreJugador);
    void setPresentador(presentador.JuegoPresentador presentador);
    void cerrar(); // Método agregado
}