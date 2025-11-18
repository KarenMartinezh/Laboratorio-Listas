package Domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * ListaSimpleCircular.java
 * Contiene la implementación de:
 * - NodoSimpleCircular<T> (package-private)
 * - public class ListaSimpleCircular<T extends Comparable<T>>
 *
 * Métodos implementados (los mismos 16 que en ListaSimple).
 */

// NodoSimpleCircular
class NodoSimpleCircular<T> {
    T dato;
    NodoSimpleCircular<T> siguiente;

    NodoSimpleCircular(T dato) {
        this.dato = dato;
        this.siguiente = this; // circular por defecto
    }
}

// Lista Simple Circular
public class ListaSimpleCircular<T extends Comparable<T>> {
    private NodoSimpleCircular<T> cabeza;
    private NodoSimpleCircular<T> cola;

    public ListaSimpleCircular() {
        cabeza = null;
        cola = null;
    }

    // 1. agregarInicio
    public void agregarInicio(T dato) {
        NodoSimpleCircular<T> nuevo = new NodoSimpleCircular<>(dato);
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
            cola.siguiente = cabeza;
        }
    }

    // 2. agregarFinal
    public void agregarFinal(T dato) {
        NodoSimpleCircular<T> nuevo = new NodoSimpleCircular<>(dato);
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
            cola.siguiente = cabeza;
        }
    }

    // 3. agregar en posición
    public void agregar(T dato, int pos) {
        if (cabeza == null || pos <= 0) {
            agregarInicio(dato);
            return;
        }
        NodoSimpleCircular<T> aux = cabeza;
        int i = 0;
        while (i < pos - 1 && aux.siguiente != cabeza) {
            aux = aux.siguiente;
            i++;
        }
        NodoSimpleCircular<T> nuevo = new NodoSimpleCircular<>(dato);
        nuevo.siguiente = aux.siguiente;
        aux.siguiente = nuevo;
        if (aux == cola) cola = nuevo;
    }

    // 4. obtenerValorNodo
    public T obtenerValorNodo(int pos) {
        NodoSimpleCircular<T> n = obtenerNodo(pos);
        return (n != null) ? n.dato : null;
    }

    // 5. obtenerNodo
    public NodoSimpleCircular<T> obtenerNodo(int pos) {
        if (pos < 0 || cabeza == null) return null;
        NodoSimpleCircular<T> aux = cabeza;
        int i = 0;
        while (i < pos && aux.siguiente != cabeza) {
            aux = aux.siguiente;
            i++;
        }
        return (i == pos) ? aux : null;
    }

    // 6. obtenerPosicionNodo
    public int obtenerPosicionNodo(T dato) {
        if (cabeza == null) return -1;
        NodoSimpleCircular<T> aux = cabeza;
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
        if (cabeza == cola) {
            cabeza = cola = null;
            return;
        }
        cabeza = cabeza.siguiente;
        cola.siguiente = cabeza;
    }

    // 10. eliminarUltimo
    public void eliminarUltimo() {
        if (cabeza == null) return;
        if (cabeza == cola) {
            cabeza = cola = null;
            return;
        }
        NodoSimpleCircular<T> aux = cabeza;
        while (aux.siguiente != cola) aux = aux.siguiente;
        aux.siguiente = cabeza;
        cola = aux;
    }

    // 11. eliminar por valor
    public void eliminar(T dato) {
        if (cabeza == null) return;
        if (cabeza.dato.equals(dato)) {
            eliminarPrimero(); return;
        }
        NodoSimpleCircular<T> aux = cabeza;
        while (aux.siguiente != cabeza && !aux.siguiente.dato.equals(dato)) {
            aux = aux.siguiente;
        }
        if (aux.siguiente.dato.equals(dato)) {
            if (aux.siguiente == cola) cola = aux;
            aux.siguiente = aux.siguiente.siguiente;
        }
    }

    // 12. modificarNodo
    public void modificarNodo(int pos, T nuevoDato) {
        NodoSimpleCircular<T> n = obtenerNodo(pos);
        if (n != null) n.dato = nuevoDato;
    }

    // 13. ordenarLista
    public void ordenarLista() {
        if (cabeza == null) return;
        boolean swapped;
        do {
            swapped = false;
            NodoSimpleCircular<T> p = cabeza;
            do {
                NodoSimpleCircular<T> q = p.siguiente;
                if (q != cabeza && p.dato.compareTo(q.dato) > 0) {
                    T tmp = p.dato;
                    p.dato = q.dato;
                    q.dato = tmp;
                    swapped = true;
                }
                p = p.siguiente;
            } while (p != cola);
        } while (swapped);
    }

    // 14. imprimirLista
    public void imprimirLista() {
        if (cabeza == null) {
            System.out.println("ListaSimpleCircular: vacío");
            return;
        }
        StringBuilder sb = new StringBuilder();
        NodoSimpleCircular<T> aux = cabeza;
        do {
            sb.append(aux.dato).append(" -> ");
            aux = aux.siguiente;
        } while (aux != cabeza);
        sb.append("(cabeza)");
        System.out.println(sb.toString());
    }

    // 15. iterator
    public Iterator<T> iterator() {
        List<T> snapshot = new ArrayList<>();
        if (cabeza != null) {
            NodoSimpleCircular<T> aux = cabeza;
            do {
                snapshot.add(aux.dato);
                aux = aux.siguiente;
            } while (aux != cabeza);
        }
        return snapshot.iterator();
    }

    // 16. borrarLista
    public void borrarLista() {
        cabeza = cola = null;
    }

    // método auxiliar: tamaño
 // método auxiliar: tamaño
    public int tamanio() {
        if (cabeza == null) return 0;
        int c = 0;
        NodoSimpleCircular<T> aux = cabeza;
        do {
            c++;
            aux = aux.siguiente;
        } while (aux != cabeza);
        return c;
    }

}
