/**
 * Creación de un nodo del árbol Red-Black
 */
public class NodoRB {
    public int valor;
    public boolean rojo;
    public NodoRB hIzquierdo;
    public NodoRB hDerecho;
    public NodoRB padre;

    /**
     * Se crean los nodos del árbol Red-Black.
     * @param valor Valor que almacenará el nodo
     * <br>
     * <b>hIzquierdo</b> Hijo izquierdo del nodo actual
     * <br>
     * <b>hDerecho</b> Hijo derecho del nodo actual
     * <br>
     * <b>padre</b> Nodo padre
     * <br>
     * <b>rojo</b> Nodo creado de color rojo
     */
    public NodoRB(int valor) {
        this.valor = valor;
        this.hIzquierdo = null;
        this.hDerecho = null;
        this.padre = null;
        this.rojo = true;
    }
}
