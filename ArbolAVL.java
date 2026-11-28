import java.util.LinkedList;
import java.util.Queue;

/**
 * Implementación de árbol AVL para realizar operaciones de inserción, 
 * eliminación, búsqueda y balanceo automático aplicando
 * rotaciones
 */
public class ArbolAVL 
{
    public NodoArbolAVL raiz;

    /**
     * Creación de un árbol AVL vacío. 
     */
    public ArbolAVL()
    {
        this.raiz=null;
    }

    /**
     * Busca un valor en el árbol
     * @param valor Valor a localizar
     * @return Nodo que continee el valor buscado o null si el valor no existe.
     */
    public NodoArbolAVL buscar(int valor) 
    {
        return buscarRec(raiz, valor);
    }

    /**
     * Realiza una búsqueda recursiva para encontrar un elemento en el árbol.
     * @param nodo Nodo en que se realiza la búsqueda
     * @param valor Valor a localizar
     * @return Nodo que contiene el valor
     */
    private NodoArbolAVL buscarRec(NodoArbolAVL nodo, int valor) 
    {
        if (nodo == null || nodo.valor == valor) {
            return nodo;
        }

        if (valor < nodo.valor) {
            return buscarRec(nodo.hizq, valor);
        } else {
            return buscarRec(nodo.hder, valor);
        }
    }

    /**
     * Muestra la estructura del árbol mediante 
     * un recorrido por niveles.
     */
    public void imprimirArbol() 
    {
        if (this.raiz == null) 
        {
            System.out.println("El arbol está vacío.");
            return;
        }

        Queue<NodoArbolAVL> queue = new LinkedList<>();
        queue.add(raiz);
        int nivel = 0;

        while (!queue.isEmpty()) 
        {
            int nivelTamaño = queue.size();
            System.out.println("Nivel " + nivel + ":");

            while (nivelTamaño > 0) 
            {
                NodoArbolAVL actual = queue.poll();
                System.out.print("[" + actual.valor + "] ");

                if (actual.hizq != null) 
                {
                    queue.add(actual.hizq);
                    System.out.print("(Izq: " + actual.hizq.valor + ") ");
                }
                if (actual.hder != null) 
                {
                    queue.add(actual.hder);
                    System.out.print("(Der: " + actual.hder.valor + ") ");
                }

                System.out.print(" | ");
                nivelTamaño--;
            }

            System.out.println("\n");
            nivel++;
        }
    }

    
    /**
     * Inserta un nuevo valor en el árbol
     * @param valor Valor que será insertado
     */
    public void insertar(int valor) 
    {
        raiz = insertarRec(raiz, valor);
    }

    /**
     * Inserta de forma recursiva un nuevo valor y
     * realiza el balanceo correspondiente.
     * @param nodo Nodo actual del árbol
     * @param valor Valor a insertar
     * @return Subárbol actualizado y balanceado
     */
    private NodoArbolAVL insertarRec(NodoArbolAVL nodo, int valor) 
    {
        if (nodo == null) 
        {
            return new NodoArbolAVL(valor);
        }

        if (valor < nodo.valor) 
        {
            nodo.hizq = insertarRec(nodo.hizq, valor);
        } 
        else if (valor > nodo.valor) 
        {
            nodo.hder = insertarRec(nodo.hder, valor);
        } 

        return balanceo(nodo);
    }

    /**
     * Elimina un valor del árbol
     * @param valor Valor que se desea eliminar
     */
    public void eliminar(int valor) 
    {
        raiz = eliminarRec(raiz, valor);
    }

    /**
     * Realiza una eliminación de un valor mediante recursividad
     * y realiza el balanceo del árbol
     * @param nodo Nodo actual del árbol
     * @param valor Valor que se desea eliminar
     * @return Subárbol actualizado y balanceado
     */
    private NodoArbolAVL eliminarRec (NodoArbolAVL nodo, int valor) 
    {
        if (nodo == null) 
        {
            return null;
        }

        if (valor < nodo.valor) 
        {
            nodo.hizq = eliminarRec(nodo.hizq, valor);
        } 
        else if (valor > nodo.valor) 
        {
            nodo.hder = eliminarRec(nodo.hder, valor);
        } 
        else 
            {
            if (nodo.hizq == null) 
            {
                return nodo.hder;
            } 
            else if (nodo.hder == null) 
            {
                return nodo.hizq;
            }
            nodo.valor = valorMinimo(nodo.hder);
            nodo.hder = eliminarRec(nodo.hder, nodo.valor);
        }
        return balanceo(nodo);
    }

    /**
     * Obtiene el valor mínimo contenido en el subárbol
     * @param nodo Nodo raíz del subárbol
     * @return El valor más pequeño contenido en ese subárbol
     */
    private int valorMinimo(NodoArbolAVL nodo) 
    {
        while (nodo.hizq != null) 
        {
            nodo = nodo.hizq;
        }
        return nodo.valor;
    }

    /**
     * Se realiza una rotación hacia la izquierda
     * @param padre Nodo sobre el que se hace la rotación
     * @return Nueva raíz del subárbol balanceado
     */
    public NodoArbolAVL RotSI(NodoArbolAVL padre)
    {
        NodoArbolAVL newraiz = padre.hder;
        NodoArbolAVL newsubizq = newraiz.hizq;

        newraiz.hizq=padre;
        padre.hder=newsubizq;

        nuevosdatos(padre);
        nuevosdatos(newraiz);
       
        return newraiz;
    }

    /**
     * Se realiza una rotación hacia la derecha
     * @param padre Nodo sobre el que se hace la rotación
     * @return Nueva raíz del subárbol balanceado
     */
    public NodoArbolAVL RotSD(NodoArbolAVL padre)
    {
        NodoArbolAVL newraiz = padre.hizq;
        NodoArbolAVL newsubder = newraiz.hder;
        
        newraiz.hder = padre;
        padre.hizq = newsubder;

        nuevosdatos(padre);
        nuevosdatos(newraiz);

        return newraiz;
    }

    /**
     * Verifica el balanceo de un nodo y aplica las rotaciones
     * necesarias para mantener las propiedades de un árbol AVL
     * @param nodo Nodo que se está balanceando
     * @return Subárbol balanceado
     */
    public NodoArbolAVL balanceo(NodoArbolAVL nodo)
    {
        nuevosdatos(nodo);

        if(nodo.balanceo > 1)
        {
            if(nodo.hder.balanceo < 0)
            {
                nodo.hder=RotSD(nodo.hder);
            }
            return RotSI(nodo);
        }
        
        if(nodo.balanceo < -1)
        {
            if(nodo.hizq.balanceo > 0)
            {
                nodo.hizq=RotSI(nodo.hizq);
            }
            return RotSD(nodo);
        }
        
        return nodo;
    }


    /**
     * Obtiene la altura de un nodo 
     * @param nodo Nodo del que se desea conocer la altura
     * @return Altura del nodo
     */
    private int getAltura(NodoArbolAVL nodo)
    {
        if(nodo == null)
        {
            return 0;
        }
        return nodo.altura;
    }


    /**
     * Actualiza la altura y el balanceo de un nodo 
     * a partir de las alturas de sus nodos hijos.
     * @param nodo Nodo cuyos datos serán actualizados
     */
    public void nuevosdatos(NodoArbolAVL nodo)
    {
        if(nodo!=null)
        {
            int newalt= 1 + getAltura(nodo.hizq);
            if(getAltura(nodo.hder)>getAltura(nodo.hizq))
            {
                newalt= 1 + getAltura(nodo.hder);
            }
            nodo.altura=newalt;
            nodo.balanceo= getAltura(nodo.hder) - getAltura(nodo.hizq);
        }   
    }
}
