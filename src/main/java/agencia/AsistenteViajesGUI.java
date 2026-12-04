package agencia;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Interfaz Swing del asistente de reserva de la agencia de viajes.
 *
 * <p>Los botones representan las ramas del árbol y actualizan la pregunta,
 * la ruta recorrida y, al llegar a una hoja, la recomendación final.</p>
 */
public class AsistenteViajesGUI extends JFrame {

    private static final Color COLOR_FONDO = new Color(244, 248, 247);
    private static final Color COLOR_PRINCIPAL = new Color(22, 105, 93);
    private static final Color COLOR_TEXTO = new Color(40, 55, 60);
    private static final Color COLOR_SECUNDARIO = new Color(231, 240, 237);

    private final ArbolDecisionViajes arbol;
    private final JLabel pregunta;
    private final JLabel numeroPaso;
    private final JTextArea ruta;
    private final JTextArea recomendacion;
    private final JButton botonIzquierdo;
    private final JButton botonDerecho;
    private final JPanel panelOpciones;

    /**
     * Crea y presenta la ventana principal del asistente.
     */
    public AsistenteViajesGUI() {
        super("Asistente de viajes");
        arbol = new ArbolDecisionViajes();
        pregunta = new JLabel("", SwingConstants.CENTER);
        numeroPaso = new JLabel("", SwingConstants.CENTER);
        ruta = new JTextArea();
        recomendacion = new JTextArea();
        botonIzquierdo = new JButton();
        botonDerecho = new JButton();
        panelOpciones = new JPanel(new GridLayout(1, 2, 14, 0));

        configurarVentana();
        construirInterfaz();
        actualizarVista();
    }

    /**
     * Configura las propiedades generales y el tamaño de la ventana.
     */
    private void configurarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(620, 560));
        setSize(760, 640);
        setLocationRelativeTo(null);
    }

    /**
     * Organiza cabecera, pregunta, botones, ruta y acción de reinicio.
     */
    private void construirInterfaz() {
        JPanel contenido = new JPanel(new BorderLayout(0, 20));
        contenido.setBackground(COLOR_FONDO);
        contenido.setBorder(new EmptyBorder(26, 34, 26, 34));
        setContentPane(contenido);

        contenido.add(crearCabecera(), BorderLayout.NORTH);
        contenido.add(crearPanelCentral(), BorderLayout.CENTER);
        contenido.add(crearPanelInferior(), BorderLayout.SOUTH);
    }

    /**
     * Crea la cabecera con el nombre y la descripción de la agencia.
     *
     * @return panel de cabecera
     */
    private JPanel crearCabecera() {
        JPanel cabecera = new JPanel();
        cabecera.setOpaque(false);
        cabecera.setLayout(new BoxLayout(cabecera, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("HORIZONTE · AGENCIA DE VIAJES");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        titulo.setForeground(COLOR_PRINCIPAL);
        JLabel subtitulo = new JLabel("Encuentren juntos el destino ideal para sus vacaciones");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitulo.setForeground(COLOR_TEXTO);

        cabecera.add(titulo);
        cabecera.add(Box.createVerticalStrut(7));
        cabecera.add(subtitulo);
        return cabecera;
    }

    /**
     * Crea la tarjeta central donde se muestran preguntas y recomendaciones.
     *
     * @return panel principal de la consulta
     */
    private JPanel crearPanelCentral() {
        JPanel tarjeta = new JPanel();
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 230, 227)),
                new EmptyBorder(24, 26, 24, 26)));
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));

        numeroPaso.setFont(new Font("SansSerif", Font.BOLD, 12));
        numeroPaso.setForeground(COLOR_PRINCIPAL);
        numeroPaso.setAlignmentX(CENTER_ALIGNMENT);

        pregunta.setFont(new Font("SansSerif", Font.BOLD, 23));
        pregunta.setForeground(COLOR_TEXTO);
        pregunta.setAlignmentX(CENTER_ALIGNMENT);

        recomendacion.setEditable(false);
        recomendacion.setLineWrap(true);
        recomendacion.setWrapStyleWord(true);
        recomendacion.setOpaque(false);
        recomendacion.setFocusable(false);
        recomendacion.setFont(new Font("SansSerif", Font.PLAIN, 15));
        recomendacion.setForeground(COLOR_TEXTO);
        recomendacion.setAlignmentX(CENTER_ALIGNMENT);
        recomendacion.setBorder(new EmptyBorder(18, 8, 8, 8));

        prepararBoton(botonIzquierdo);
        prepararBoton(botonDerecho);
        botonIzquierdo.addActionListener(evento -> elegirRama(true));
        botonDerecho.addActionListener(evento -> elegirRama(false));
        panelOpciones.setOpaque(false);
        panelOpciones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        panelOpciones.add(botonIzquierdo);
        panelOpciones.add(botonDerecho);

        tarjeta.add(numeroPaso);
        tarjeta.add(Box.createVerticalStrut(18));
        tarjeta.add(pregunta);
        tarjeta.add(Box.createVerticalStrut(28));
        tarjeta.add(panelOpciones);
        tarjeta.add(recomendacion);
        return tarjeta;
    }

    /**
     * Aplica el estilo común a un botón de respuesta.
     *
     * @param boton botón que se va a preparar
     */
    private void prepararBoton(JButton boton) {
        boton.setFont(new Font("SansSerif", Font.BOLD, 15));
        boton.setForeground(Color.WHITE);
        boton.setBackground(COLOR_PRINCIPAL);
        boton.setFocusPainted(false);
        boton.setBorder(new EmptyBorder(12, 16, 12, 16));
        boton.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
    }

    /**
     * Crea la zona inferior con la ruta de decisiones y el reinicio.
     *
     * @return panel inferior de la ventana
     */
    private JPanel crearPanelInferior() {
        JPanel inferior = new JPanel(new BorderLayout(0, 10));
        inferior.setOpaque(false);

        JLabel etiquetaRuta = new JLabel("SU RUTA");
        etiquetaRuta.setFont(new Font("SansSerif", Font.BOLD, 11));
        etiquetaRuta.setForeground(COLOR_PRINCIPAL);

        ruta.setEditable(false);
        ruta.setLineWrap(true);
        ruta.setWrapStyleWord(true);
        ruta.setFocusable(false);
        ruta.setBackground(COLOR_SECUNDARIO);
        ruta.setForeground(COLOR_TEXTO);
        ruta.setFont(new Font("SansSerif", Font.PLAIN, 13));
        ruta.setBorder(new EmptyBorder(10, 12, 10, 12));

        JButton reiniciar = new JButton("Reiniciar consulta");
        reiniciar.setFont(new Font("SansSerif", Font.BOLD, 13));
        reiniciar.setForeground(COLOR_PRINCIPAL);
        reiniciar.setBackground(Color.WHITE);
        reiniciar.setFocusPainted(false);
        reiniciar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_PRINCIPAL),
                new EmptyBorder(9, 14, 9, 14)));
        reiniciar.addActionListener(evento -> {
            arbol.reiniciar();
            actualizarVista();
        });

        JPanel rutaPanel = new JPanel(new BorderLayout(0, 7));
        rutaPanel.setOpaque(false);
        rutaPanel.add(etiquetaRuta, BorderLayout.NORTH);
        rutaPanel.add(ruta, BorderLayout.CENTER);
        inferior.add(rutaPanel, BorderLayout.CENTER);

        JPanel botonPanel = new JPanel();
        botonPanel.setOpaque(false);
        botonPanel.add(reiniciar);
        inferior.add(botonPanel, BorderLayout.SOUTH);
        return inferior;
    }

    /**
     * Registra la elección del usuario y refresca todos los elementos visibles.
     *
     * @param izquierda {@code true} si se eligió la opción izquierda
     */
    private void elegirRama(boolean izquierda) {
        if (izquierda) {
            arbol.avanzarIzquierda();
        } else {
            arbol.avanzarDerecha();
        }
        actualizarVista();
    }

    /**
     * Sincroniza preguntas, botones, ruta y recomendación con el nodo actual.
     */
    private void actualizarVista() {
        NodoArbol actual = arbol.getActual();
        List<String> decisiones = arbol.getHistorial();

        if (actual.esHoja()) {
            numeroPaso.setText("DESTINO RECOMENDADO");
            pregunta.setText("¡Tenemos un destino para ustedes!");
            recomendacion.setText(actual.getTexto());
            panelOpciones.setVisible(false);
        } else {
            numeroPaso.setText("PREGUNTA " + (decisiones.size() + 1) + " DE 3");
            pregunta.setText(actual.getTexto());
            recomendacion.setText("");
            botonIzquierdo.setText(actual.getOpcionIzquierda());
            botonDerecho.setText(actual.getOpcionDerecha());
            panelOpciones.setVisible(true);
        }

        ruta.setText(decisiones.isEmpty()
                ? "Aún no han tomado decisiones."
                : String.join("  ›  ", decisiones));
        revalidate();
        repaint();
    }
}
