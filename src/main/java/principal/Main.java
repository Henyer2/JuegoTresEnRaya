package principal;

import javax.swing.SwingUtilities;
import vista.VistaInicio;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VistaInicio vistaInicio = new VistaInicio();
            vistaInicio.setVisible(true);
        });
    }
}
