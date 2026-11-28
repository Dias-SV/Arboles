/**
 * Creación de un nodo del árbol AVL. 
 */
public class NodoArbolAVL 
{
    int valor;
    int altura;
    int balanceo;
    NodoArbolAVL hizq;
    NodoArbolAVL hder;

    /**
     * Se crean los nodos del árbol AVL.
     * @param valor Valor que almacenará el nodo
     * <br>
     * <b>altura</b> Altura del nodo dentro del árbol
     * <br>
     * <b>balanceo</b> Calciulado a partir de las alturas de los subárboles
     * <br>
     * <b>hIzquierdo</b> Hijo izquierdo del nodo actual
     * <br>
     * <b>hDerecho</b> Hijo derecho del nodo actual
     */
    public NodoArbolAVL(int valor)
    {
        this.valor=valor;
        this.altura=1;
        this.balanceo=0;
        this.hizq=null;
        this.hder=null;
    }
}
