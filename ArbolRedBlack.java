import java.util.LinkedList;
import java.util.Queue;

/**
 * Implementación de árbol Red-Black para realizar operaciones
 * de inserción, eliminación, búsqueda y recorridos, mateniendo 
 * las propiedades de balanceo con los recolores y rotaciones.
 */
public class ArbolRedBlack {

    public NodoRB raiz;
    public final NodoRB nil; //usado para las hojas

    /**
     * Creación de un árbol Red-Black vacío. 
     */
    public ArbolRedBlack() {
        nil = new NodoRB(0);
        nil.rojo = false;
        nil.hDerecho = nil;
        nil.hIzquierdo = nil;
        nil.padre = nil;
        this.raiz = nil;
    }

    /**
     * Obtiene el abuelo de un nodo
     * @param nodo Nodo del que se obtiene el abuelo
     * @return Nodo abuelo o nodo centinela en caso de no existir
     */
    public NodoRB abuelo(NodoRB nodo) {
        if ((nodo != nil) && (nodo.padre != nil)) {
		    return nodo.padre.padre;
        } else {
		    return nil;
        }
    }

    /**
     * Obtiene el tío de un nodo
     * @param nodo Nodo del que se obtiene el tío
     * @return Nodo tío correspondiente
     */
    public NodoRB tio(NodoRB nodo) {
        NodoRB a = abuelo(nodo);
        if (nodo.padre == a.hIzquierdo) {
		    return a.hDerecho;
        } else {
		    return a.hIzquierdo;
        }
    }

    /**
     * Obtiene el hermano de un nodo
     * @param nodo Nodo del que se obtiene el hermano
     * @return Nodo hermano correspondiente
     */
    public NodoRB hermano(NodoRB nodo) {
        if (nodo == nodo.padre.hIzquierdo) {
            return nodo.padre.hDerecho;
        } else {
            return nodo.padre.hIzquierdo;
        }
    }

    /**
     * Inserva un nuevo valor en el árbol Red-Black
     * 
     * @param valor Valor que se desea insertar
     */
    public void insertar(int valor) {
        NodoRB nuevo = new NodoRB(valor);
        nuevo.hIzquierdo = nil;
        nuevo.hDerecho = nil;
        nuevo.padre = nil;

        NodoRB padre = nil;
        NodoRB actual = raiz;

        while (actual != nil) {
            padre = actual;
            if (valor < actual.valor) {
                actual = actual.hIzquierdo;
            } else if (valor > actual.valor) {
                actual = actual.hDerecho;
            } else {
                return;
            }
        }

        nuevo.padre = padre;
        if (padre == nil) {
            raiz = nuevo;
        } else if (valor < padre.valor) {
            padre.hIzquierdo = nuevo;
        } else {
            padre.hDerecho = nuevo;
        }

        insercionCaso1(nuevo);
    }

    /**
     * Aplica el primer caso de corrección posteior
     * a una inserción
     * @param nodo Nodo insertado
     */
    public void insercionCaso1(NodoRB nodo) {
        if (nodo.padre == nil) {
            nodo.rojo = false;
        } else {
            insercionCaso2(nodo);
        }
    }

    /**
     * Verifica si el nodo insertado requiere ajustes adicionales
     * después de la inserción
     * @param nodo Nodo insertado
     */
    public void insercionCaso2(NodoRB nodo) {
        if (!nodo.padre.rojo) {
            return;
        } else {
            insercionCaso3(nodo);
        }
    }

    /**
     * Aplica reoloreos cuando el nodo es rojo
     * @param nodo Nodo insertado
     */
    public void insercionCaso3(NodoRB nodo) {
        NodoRB tio = tio(nodo);
        if (tio.rojo) {
		    nodo.padre.rojo = false;
		    tio.rojo = false;
		    NodoRB abuelo = abuelo(nodo);
            abuelo.rojo = true;
		    insercionCaso1(abuelo);
	    } else {
    		insercionCaso4(nodo);
        }
    }

    /**
     * Realiza las rotaciones necesarias para 
     * preparar el balanceo del árbol
     * @param nodo Nodo insertado
     */
    public void insercionCaso4(NodoRB nodo) {
        NodoRB abuelo = abuelo(nodo);

	    if ((nodo == nodo.padre.hDerecho) && (nodo.padre == abuelo.hIzquierdo)) {
		    rotarIzquierda(nodo.padre);
		    nodo = nodo.hIzquierdo;
	    } else if ((nodo == nodo.padre.hIzquierdo) && (nodo.padre == abuelo.hDerecho)) {
		    rotarDerecha(nodo.padre);
		    nodo = nodo.hDerecho;
	    }
	    insercionCaso5(nodo);
    }

    /**
     * Ejecuta la rotación y recoloreo final necesarios para 
     * mantener las propiedades de Red-Black
     * @param nodo Nodo insertado
     */
    public void insercionCaso5(NodoRB nodo) {
        NodoRB abuelo = abuelo(nodo);
        nodo.padre.rojo = false;
	    abuelo.rojo = true;
	    if ((nodo == nodo.padre.hIzquierdo) && (nodo.padre == abuelo.hIzquierdo)) {
		    rotarDerecha(abuelo);
	    } else {
    		rotarIzquierda(abuelo);
	    }   
    }

    /**
     * Realiza una rotación simple hacia la izquierda
     * sobre el subárbol indicado
     * @param nodo Raíz del subárbol
     */ 
    public void rotarIzquierda(NodoRB nodo) {
        NodoRB aux = nodo.hDerecho;
        nodo.hDerecho = aux.hIzquierdo;
        if (aux.hIzquierdo != nil) {
            aux.hIzquierdo.padre = nodo;
        }

        aux.padre = nodo.padre;
        if (nodo.padre == nil) {
            raiz = aux;
        } else if (nodo == nodo.padre.hIzquierdo) {
            nodo.padre.hIzquierdo = aux;
        } else {
            nodo.padre.hDerecho = aux;
        }
        aux.hIzquierdo = nodo;
        nodo.padre = aux;
    }
    
    /**
     * Realiza una rotación simple hacia la derecha
     * sobre el subárbol indicado
     * @param nodo Raíz del subárbol
     */
    public void rotarDerecha(NodoRB nodo) {
        NodoRB aux = nodo.hIzquierdo;
        nodo.hIzquierdo = aux.hDerecho;
        if (aux.hDerecho != nil) {
            aux.hDerecho.padre = nodo;
        }

        aux.padre = nodo.padre;
        if (nodo.padre == nil) {
            raiz = aux;
        } else if (nodo == nodo.padre.hDerecho) {
            nodo.padre.hDerecho = aux;
        } else {
            nodo.padre.hIzquierdo = aux;
        }
        aux.hDerecho = nodo;
        nodo.padre = aux;
    }

    /**
     * Busca un valor dentro del árbol
     * @param valor Valor que se deaea localizar
     * @return Nodo que contiene el valor buscado o el 
     * nodo centinela si no existe
     */
    public NodoRB buscar(int valor) {
        return buscarRec(raiz, valor);
    }

    /**
     * Realiza la búsqueda recursiva de un valor 
     * @param nodo Nodo actual del recorrido
     * @param valor Valor que se deesea buscar
     * @return Nodo encontrado 
     */
    private NodoRB buscarRec(NodoRB nodo, int valor) {
        if (nodo == nil || nodo.valor == valor) {
            return nodo;
        }

        if (valor < nodo.valor) {
            return buscarRec(nodo.hIzquierdo, valor);
        } else {
            return buscarRec(nodo.hDerecho, valor);
        }
    }

    
    /**
     * Realiza la eliminación de un valor y hace los ajustes
     * para conservar el balance
     * @param valor Valor que se desea eliminar
     */
    public void eliminar(int valor) { 
        NodoRB nodo = buscar(valor);
        if (nodo == nil) {
            System.out.println("No hay un nodo con este valor");
            return;
        }

        NodoRB auxiliar = nodo;
        if (nodo.hIzquierdo != nil && nodo.hDerecho != nil) {
            auxiliar = nodo.hDerecho;
            while (auxiliar.hIzquierdo != nil) { //agarra el nodo hasta la izquierda del subarbol derecho
                auxiliar = auxiliar.hIzquierdo;
            }
            nodo.valor = auxiliar.valor;
        }

        NodoRB hijo = nil;
        if (auxiliar.hIzquierdo != nil) {
            hijo = auxiliar.hIzquierdo;
        } else {
            hijo = auxiliar.hDerecho;
        }

        hijo.padre = auxiliar.padre;
        if (auxiliar.padre == nil) {
            raiz = hijo;
        } else if (auxiliar == auxiliar.padre.hIzquierdo) {
            auxiliar.padre.hIzquierdo = hijo;
        } else {
            auxiliar.padre.hDerecho = hijo;
        }

        if (!auxiliar.rojo) {
            if (hijo.rojo) {
                hijo.rojo = false;
            } else {
                eliminarCaso1(hijo);
            }
        }

        if (raiz != nil) 
        {
          raiz.rojo = false;
        }

        nil.padre = nil;
    }

    /**
     * Primer caso de correción después de una eliminación
     * @param nodo Nodo sobre el que se hace el ajuste
     */
    public void eliminarCaso1(NodoRB nodo) {
        if (nodo.padre != nil) {
            eliminarCaso2(nodo);
        }
    }

    /**
     * Segundo caso de corrección después de una eliminación
     * @param nodo Nodo sobre el que se hace el ajuste
     */
    public void eliminarCaso2(NodoRB nodo) {
        NodoRB hermano = hermano(nodo);
        if (hermano == nil) {
            return;
        }
        if (hermano.rojo) {
            nodo.padre.rojo = true;
            hermano.rojo = false;
            if (nodo == nodo.padre.hIzquierdo) {
                rotarIzquierda(nodo.padre);
            } else {
                rotarDerecha(nodo.padre);
            }
        }
        eliminarCaso3(nodo);
    }

    /**
     Tercer caso de corrección después de una eliminación
     * @param nodo Nodo sobre el que se hace el ajuste
     */
    public void eliminarCaso3(NodoRB nodo) {
        NodoRB hermano = hermano(nodo);
        if (hermano == nil) {
            return;
        }
        if (!nodo.padre.rojo && !hermano.rojo && !hermano.hIzquierdo.rojo && !hermano.hDerecho.rojo) {
            hermano.rojo = true;
            eliminarCaso1(nodo.padre);
        } else {
            eliminarCaso4(nodo);
        }
    }

    /**
     Cuarto caso de corrección después de una eliminación
     * @param nodo Nodo sobre el que se hace el ajuste
     */
    public void eliminarCaso4(NodoRB nodo) {
        NodoRB hermano = hermano(nodo);
        if (hermano == nil) {
            return;
        }
        if (nodo.padre.rojo && !hermano.rojo && !hermano.hIzquierdo.rojo && !hermano.hDerecho.rojo) {
            hermano.rojo = true;
            nodo.padre.rojo = false;
        } else {
            eliminarCaso5(nodo);
        }
    }

    /**
     Quinto caso de corrección después de una eliminación
     * @param nodo Nodo sobre el que se hace el ajuste
     */
    public void eliminarCaso5(NodoRB nodo) {
        NodoRB hermano = hermano(nodo);
        if (hermano == nil) {
            return;
        }
        if (nodo == nodo.padre.hIzquierdo && !hermano.rojo && hermano.hIzquierdo.rojo && !hermano.hDerecho.rojo) {
            hermano.rojo = true;
            hermano.hIzquierdo.rojo = false;
            rotarDerecha(hermano);
        } else if (nodo == nodo.padre.hDerecho && !hermano.rojo && !hermano.hIzquierdo.rojo && hermano.hDerecho.rojo) {
            hermano.rojo = true;
            hermano.hDerecho.rojo = false;
            rotarIzquierda(hermano);
        }
        eliminarCaso6(nodo);
    }

    /**
     Sexto caso de corrección después de una eliminación
     * @param nodo Nodo sobre el que se hace el ajuste
     */
    public void eliminarCaso6(NodoRB nodo) {
        NodoRB hermano = hermano(nodo);
        if (hermano == nil) {
            return;
        }
        hermano.rojo = nodo.padre.rojo;
        nodo.padre.rojo = false;
        if (nodo == nodo.padre.hIzquierdo) {
            hermano.hDerecho.rojo = false;
            rotarIzquierda(nodo.padre);
        } else {
            hermano.hIzquierdo.rojo = false;
            rotarDerecha(nodo.padre);
        }
    }

    /**
     * Realiza un recorrido inorden del árbol
     * @param nodo Nodo donde inicia el recorrido
     */
    public void inorden(NodoRB nodo) {
        if (nodo == nil) {
            return;
        }
        inorden(nodo.hIzquierdo);
        System.out.print(nodo.valor + " ");
        inorden(nodo.hDerecho);
    }

    /**
     * Realiza un recorrido preorden del árbol
     * @param nodo Nodo donde inicia el recorrido
     */
    public void preorden(NodoRB nodo) {
        if (nodo == nil) {
            return;
        }
        System.out.print(nodo.valor + " ");
        preorden(nodo.hIzquierdo);
        preorden(nodo.hDerecho);
    }

    /**
     * Realiza un recorrido postorden del árbol
     * @param nodo Nodo donde inicia el recorrido
     */
    public void posorden(NodoRB nodo) {
        if (nodo == nil) {
            return;
        }
        posorden(nodo.hIzquierdo);
        posorden(nodo.hDerecho);
        System.out.print(nodo.valor + " ");
    }

    /**
     * Muestra la estructura del árbol mediante 
     * un recorrido por niveles
     */
    public void imprimirArbol() {
        if (raiz == nil) {
            System.out.println("El arbol esta vacio.");
            return;
        }

        Queue<NodoRB> queue = new LinkedList<>();
        queue.add(raiz);
        int nivel = 0;

        while (!queue.isEmpty()) {
            int nivelTamano = queue.size();
            System.out.println("Nivel " + nivel + ":");

            while (nivelTamano > 0) {
                NodoRB actual = queue.poll();
                System.out.print("[" + actual.valor + "] Color: " + (actual.rojo ? "Rojo" : "Negro"));

                if (actual.hIzquierdo != nil) {
                    queue.add(actual.hIzquierdo);
                    System.out.print("(Izq: " + actual.hIzquierdo.valor + ") ");
                }
                if (actual.hDerecho != nil) {
                    queue.add(actual.hDerecho);
                    System.out.print("(Der: " + actual.hDerecho.valor + ") ");
                }

                System.out.print(" | ");
                nivelTamano--;
            }

            System.out.println("\n");
            nivel++;
        }
    }
}

