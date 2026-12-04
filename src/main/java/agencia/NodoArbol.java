package agencia;

/**
 * Representa un nodo de un árbol binario de decisiones.
 *
 * <p>Un nodo interno contiene una pregunta y las dos opciones que conducen
 * a sus hijos. Una hoja contiene el texto de una recomendación final.</p>
 */
public class NodoArbol {

    private final String texto;
    private final String opcionIzquierda;
    private final String opcionDerecha;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    /**
     * Crea un nodo de decisión con dos opciones.
     *
     * @param texto pregunta que se presenta al usuario
     * @param opcionIzquierda texto de la opción que conduce al hijo izquierdo
     * @param opcionDerecha texto de la opción que conduce al hijo derecho
     */
    public NodoArbol(String texto, String opcionIzquierda, String opcionDerecha) {
        this.texto = texto;
        this.opcionIzquierda = opcionIzquierda;
        this.opcionDerecha = opcionDerecha;
    }

    /**
     * Crea una hoja que contiene una recomendación turística.
     *
     * @param texto nombre, descripción y recomendación del destino
     */
    public NodoArbol(String texto) {
        this(texto, null, null);
    }

    /**
     * Devuelve la pregunta o la recomendación guardada en este nodo.
     *
     * @return contenido descriptivo del nodo
     */
    public String getTexto() {
        return texto;
    }

    /**
     * Devuelve el texto de la opción asociada al hijo izquierdo.
     *
     * @return opción izquierda, o {@code null} si el nodo es una hoja
     */
    public String getOpcionIzquierda() {
        return opcionIzquierda;
    }

    /**
     * Devuelve el texto de la opción asociada al hijo derecho.
     *
     * @return opción derecha, o {@code null} si el nodo es una hoja
     */
    public String getOpcionDerecha() {
        return opcionDerecha;
    }

    /**
     * Devuelve el hijo izquierdo de este nodo.
     *
     * @return nodo de la rama izquierda
     */
    public NodoArbol getIzquierdo() {
        return izquierdo;
    }

    /**
     * Asigna el hijo izquierdo de este nodo.
     *
     * @param izquierdo nodo que se conectará a la rama izquierda
     */
    public void setIzquierdo(NodoArbol izquierdo) {
        this.izquierdo = izquierdo;
    }

    /**
     * Devuelve el hijo derecho de este nodo.
     *
     * @return nodo de la rama derecha
     */
    public NodoArbol getDerecho() {
        return derecho;
    }

    /**
     * Asigna el hijo derecho de este nodo.
     *
     * @param derecho nodo que se conectará a la rama derecha
     */
    public void setDerecho(NodoArbol derecho) {
        this.derecho = derecho;
    }

    /**
     * Determina si el nodo no tiene hijos y, por tanto, es una hoja.
     *
     * @return {@code true} si no existe ninguno de sus dos hijos
     */
    public boolean esHoja() {
        return izquierdo == null && derecho == null;
    }
}
