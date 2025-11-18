package Domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * ListaDobleCircular.java
 * Contiene la implementación de:
 * - NodoDobleCircular<T> (package-private)
 * - public class ListaDobleCircular<T extends Comparable<T>>
 *
 * Métodos implementados (16 genéricos).
 */

// NodoDobleCircular
class NodoDobleCircular<T> {
    T dato;
    NodoDobleCircular<T> siguiente;
    NodoDobleCircular<T> anterior;

    NodoDobleCircular(T dato) {
        this.dato = dato;
        this.siguiente = this;
        this.anterior = this;
    }
}

// ListaDobleCircular
public class ListaDobleCircular<T extends Comparable<T>> {
    private NodoDobleCircular<T> cabeza;

    public ListaDobleCircular() {
        cabeza = null;
    }

    // 1. agregarInicio
    public void agregarInicio(T dato) {
        NodoDobleCircular<T> nuevo = new NodoDobleCircular<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoDobleCircular<T> cola = cabeza.anterior;
            nuevo.siguiente = cabeza;
            nuevo.anterior = cola;
            cola.siguiente = nuevo;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }
    }

    // 2. agregarFinal
    public void agregarFinal(T dato) {
        NodoDobleCircular<T> nuevo = new NodoDobleCircular<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoDobleCircular<T> cola = cabeza.anterior;
            nuevo.siguiente = cabeza;
            nuevo.anterior = cola;
            cola.siguiente = nuevo;
            cabeza.anterior = nuevo;
        }
    }

    // 3. agregar en posición
    public void agregar(T dato, int pos) {
        if (cabeza == null || pos <= 0) {
            agregarInicio(dato);
            return;
        }
        NodoDobleCircular<T> aux = cabeza;
        int i = 0;
        while (i < pos - 1 && aux.siguiente != cabeza) {
            aux = aux.siguiente;
            i++;
        }
        if (aux.siguiente == cabeza) {
            agregarFinal(dato);
        } else {
            NodoDobleCircular<T> nuevo = new NodoDobleCircular<>(dato);
            nuevo.siguiente = aux.siguiente;
            nuevo.anterior = aux;
            aux.siguiente.anterior = nuevo;
            aux.siguiente = nuevo;
        }
    }

    // 4. obtenerValorNodo
    public T obtenerValorNodo(int pos) {
        NodoDobleCircular<T> n = obtenerNodo(pos);
        return (n != null) ? n.dato : null;
    }

    // 5. obtenerNodo
    public NodoDobleCircular<T> obtenerNodo(int pos) {
        if (pos < 0 || cabeza == null) return null;
        NodoDobleCircular<T> aux = cabeza;
        int i = 0;
        do {
            if (i == pos) return aux;
            aux = aux.siguiente;
            i++;
        } while (aux != cabeza);
        return null;
    }

    // 6. obtenerPosicionNodo
    public int obtenerPosicionNodo(T dato) {
        if (cabeza == null) return -1;
        NodoDobleCircular<T> aux = cabeza;
        int i = 0;
        do {
            if (aux.dato.equals(dato)) return i;
            aux = aux.siguiente;
            i++;
        } while (aux != cabeza);
        return -1;
    }

    // 7. indiceValido
    public boolean indiceValido(int pos) {
        return pos >= 0 && pos < tamanio();
    }

    // 8. estaVacia
    public boolean estaVacia() {
        return cabeza == null;
    }

    // 9. eliminarPrimero
    public void eliminarPrimero() {
        if (cabeza == null) return;
        if (cabeza.siguiente == cabeza) {
            cabeza = null;
        } else {
            NodoDobleCircular<T> cola = cabeza.anterior;
            cabeza = cabeza.siguiente;
            cabeza.anterior = cola;
            cola.siguiente = cabeza;
        }
    }

    // 10. eliminarUltimo
    public void eliminarUltimo() {
        if (cabeza == null) return;
        if (cabeza.siguiente == cabeza) {
            cabeza = null;
        } else {
            NodoDobleCircular<T> cola = cabeza.anterior;
            cola.anterior.siguiente = cabeza;
            cabeza.anterior = cola.anterior;
        }
    }

    // 11. eliminar por valor
    public void eliminar(T dato) {
        if (cabeza == null) return;
        if (cabeza.dato.equals(dato)) {
            eliminarPrimero(); return;
        }
        NodoDobleCircular<T> aux = cabeza.siguiente;
        while (aux != cabeza && !aux.dato.equals(dato)) {
            aux = aux.siguiente;
        }
        if (aux != cabeza) {
            aux.anterior.siguiente = aux.siguiente;
            aux.siguiente.anterior = aux.anterior;
        }
    }

    // 12. modificarNodo
    public void modificarNodo(int pos, T nuevoDato) {
        NodoDobleCircular<T> n = obtenerNodo(pos);
        if (n != null) n.dato = nuevoDato;
    }

    // 13. ordenarLista
    public void ordenarLista() {
        if (cabeza == null) return;
        boolean swapped;
        do {
            swapped = false;
            NodoDobleCircular<T> p = cabeza;
            do {
                if (p.siguiente != cabeza && p.dato.compareTo(p.siguiente.dato) > 0) {
                    T tmp = p.dato;
                    p.dato = p.siguiente.dato;
                    p.siguiente.dato = tmp;
                    swapped = true;
                }
                p = p.siguiente;
            } while (p != cabeza);
        } while (swapped);
    }

    // 14. imprimirLista
    public void imprimirLista() {
        if (cabeza == null) {
            System.out.println("ListaDobleCircular: vacío");
            return;
        }
        StringBuilder sb = new StringBuilder();
        NodoDobleCircular<T> aux = cabeza;
        do {
            sb.append(aux.dato).append(" <-> ");
            aux = aux.siguiente;
        } while (aux != cabeza);
        System.out.println(sb.toString() + "(circular)");
    }

    // 15. iterator
    public Iterator<T> iterator() {
        List<T> snapshot = new ArrayList<>();
        if (cabeza != null) {
            NodoDobleCircular<T> aux = cabeza;
            do {
                snapshot.add(aux.dato);
                aux = aux.siguiente;
            } while (aux != cabeza);
        }
        return snapshot.iterator();
    }

    // 16. borrarLista
    public void borrarLista() {
        cabeza = null;
    }

    
 // método auxiliar: tamaño
    public int tamanio() {
        int c = 0;
        NodoDobleCircular<T> aux = cabeza;
        while (aux != null) {
            c++;
            aux = aux.siguiente;
        }
        return c;
    }

}
