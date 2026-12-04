package agencia;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Construye y recorre el árbol binario que recomienda destinos de vacaciones.
 *
 * <p>Las respuestas afirmativas se enlazan con el hijo izquierdo y las
 * negativas con el derecho, hasta alcanzar una de las ocho hojas.</p>
 */
public class ArbolDecisionViajes {

    private final NodoArbol raiz;
    private NodoArbol actual;
    private final List<String> historial;

    /**
     * Construye el árbol completo y deja el recorrido en la pregunta raíz.
     */
    public ArbolDecisionViajes() {
        raiz = construirArbol();
        actual = raiz;
        historial = new ArrayList<>();
    }

    /**
     * Crea y conecta manualmente los tres niveles de decisiones y sus hojas.
     *
     * @return raíz del árbol de decisiones
     */
    public final NodoArbol construirArbol() {
        NodoArbol raizArbol = new NodoArbol(
                "¿Prefieren Playa o Montaña?", "Playa", "Montaña");
        NodoArbol playa = new NodoArbol(
                "¿Viajan con niños pequeños?", "Sí", "No");
        NodoArbol montana = new NodoArbol(
                "¿Viajan con niños pequeños?", "Sí", "No");
        NodoArbol playaNinos = new NodoArbol(
                "¿Buscan hotel todo incluido?", "Sí", "No");
        NodoArbol playaAdultos = new NodoArbol(
                "¿Buscan hotel todo incluido?", "Sí", "No");
        NodoArbol montanaNinos = new NodoArbol(
                "¿Buscan hotel todo incluido?", "Sí", "No");
        NodoArbol montanaAdultos = new NodoArbol(
                "¿Buscan hotel todo incluido?", "Sí", "No");

        /*
         * Cada pregunta se conecta con dos subárboles. En el tercer nivel,
         * los cuatro nodos de decisión se enlazan a dos destinos cada uno,
         * lo que produce exactamente ocho recomendaciones en las hojas.
         */
        raizArbol.setIzquierdo(playa);
        raizArbol.setDerecho(montana);
        playa.setIzquierdo(playaNinos);
        playa.setDerecho(playaAdultos);
        montana.setIzquierdo(montanaNinos);
        montana.setDerecho(montanaAdultos);

        playaNinos.setIzquierdo(new NodoArbol(
                "Cancún, México\n\n"
                        + "Playas cálidas y hoteles familiares con clubes infantiles, "
                        + "piscinas y comidas incluidas.\n"
                        + "Recomendación: elijan un resort con actividades supervisadas "
                        + "para que toda la familia disfrute."));
        playaNinos.setDerecho(new NodoArbol(
                "San Diego, Estados Unidos\n\n"
                        + "Playas tranquilas, el famoso zoológico y parques ideales "
                        + "para explorar en familia.\n"
                        + "Recomendación: alójense cerca de Mission Bay y organicen "
                        + "las comidas a su propio ritmo."));
        playaAdultos.setIzquierdo(new NodoArbol(
                "Punta Cana, República Dominicana\n\n"
                        + "Playas caribeñas y una amplia oferta de resorts todo incluido.\n"
                        + "Recomendación: aprovechen las actividades acuáticas y "
                        + "las excursiones incluidas en el alojamiento."));
        playaAdultos.setDerecho(new NodoArbol(
                "Algarve, Portugal\n\n"
                        + "Calas, acantilados y pueblos costeros con gran variedad "
                        + "de restaurantes locales.\n"
                        + "Recomendación: alquilen un auto para descubrir playas "
                        + "y probar la gastronomía regional."));
        montanaNinos.setIzquierdo(new NodoArbol(
                "Whistler, Canadá\n\n"
                        + "Un destino de montaña con actividades para niños en todas "
                        + "las estaciones y alojamientos con paquetes familiares.\n"
                        + "Recomendación: busquen un paquete que agrupe comidas, "
                        + "actividades y hospedaje."));
        montanaNinos.setDerecho(new NodoArbol(
                "Interlaken, Suiza\n\n"
                        + "Paisajes alpinos, lagos y excursiones sencillas para "
                        + "disfrutar con niños.\n"
                        + "Recomendación: usen los trenes regionales y elijan "
                        + "un hospedaje con cocina."));
        montanaAdultos.setIzquierdo(new NodoArbol(
                "Aspen, Estados Unidos\n\n"
                        + "Montañas espectaculares, senderos y resorts que ofrecen "
                        + "paquetes completos de estancia y actividades.\n"
                        + "Recomendación: comparen paquetes de temporada con comidas "
                        + "y pases incluidos."));
        montanaAdultos.setDerecho(new NodoArbol(
                "Patagonia, Argentina y Chile\n\n"
                        + "Montañas, glaciares y rutas de senderismo para viajeros "
                        + "que prefieren organizar su propia aventura.\n"
                        + "Recomendación: planifiquen las caminatas según la temporada "
                        + "y reserven refugios con anticipación."));

        return raizArbol;
    }

    /**
     * Devuelve la raíz del árbol.
     *
     * @return nodo de la primera pregunta
     */
    public NodoArbol getRaiz() {
        return raiz;
    }

    /**
     * Devuelve el nodo en el que se encuentra actualmente el recorrido.
     *
     * @return nodo actual
     */
    public NodoArbol getActual() {
        return actual;
    }

    /**
     * Avanza por la rama izquierda y guarda la respuesta elegida.
     */
    public void avanzarIzquierda() {
        avanzar(true);
    }

    /**
     * Avanza por la rama derecha y guarda la respuesta elegida.
     */
    public void avanzarDerecha() {
        avanzar(false);
    }

    /**
     * Registra la opción elegida y actualiza el puntero al nodo hijo.
     *
     * @param izquierda {@code true} para avanzar a la izquierda; de lo
     *                  contrario, avanza a la derecha
     */
    private void avanzar(boolean izquierda) {
        if (actual == null) {
            throw new IllegalStateException("No hay un nodo actual en el recorrido.");
        }
        if (actual.esHoja()) {
            throw new IllegalStateException("El recorrido ya llegó a un destino final.");
        }

        String opcion = izquierda
                ? actual.getOpcionIzquierda()
                : actual.getOpcionDerecha();
        NodoArbol siguiente = izquierda
                ? actual.getIzquierdo()
                : actual.getDerecho();

        historial.add(opcion);
        actual = siguiente;
    }

    /**
     * Reinicia el recorrido y borra todas las respuestas anteriores.
     */
    public void reiniciar() {
        actual = raiz;
        historial.clear();
    }

    /**
     * Devuelve una vista de solo lectura de las decisiones tomadas.
     *
     * @return historial ordenado desde la primera respuesta
     */
    public List<String> getHistorial() {
        return Collections.unmodifiableList(historial);
    }
}
