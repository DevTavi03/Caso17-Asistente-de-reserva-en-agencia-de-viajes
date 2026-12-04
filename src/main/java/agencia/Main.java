package agencia;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada de la aplicación de recomendaciones de viaje.
 */
public class Main {

    /**
     * Inicia la interfaz gráfica en el hilo de eventos de Swing.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AsistenteViajesGUI asistente = new AsistenteViajesGUI();
            asistente.setVisible(true);
        });
    }
}
