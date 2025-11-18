package Domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * ListaDoble.java
 * Contiene la implementación de:
 * - NodoDoble<T> (package-private)
 * - public class ListaDoble<T extends Comparable<T>>
 *
 * Métodos implementados (16 genéricos).
 */

// NodoDoble
class NodoDoble<T> {
    T dato;
    NodoDoble<T> siguiente;
    NodoDoble<T> anterior;

    NodoDoble(T dato) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }
}

// ListaDoble
public class ListaDoble<T extends Comparable<T>> {
    private NodoDoble<T> cabeza;
    private NodoDoble<T> cola;

    public ListaDoble() {
        cabeza = cola = null;
    }

    // 1. agregarInicio
    public void agregarInicio(T dato) {
        NodoDoble<T> nuevo = new NodoDoble<>(dato);
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }
    }

    // 2. agregarFinal
    public void agregarFinal(T dato) {
        NodoDoble<T> nuevo = new NodoDoble<>(dato);
        if (cola == null) {
            cabeza = cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }
    }

    // 3. agregar en posición
    public void agregar(T dato, int pos) {
        if (cabeza == null || pos <= 0) {
            agregarInicio(dato);
            return;
        }
        NodoDoble<T> aux = cabeza;
        int i = 0;
        while (i < pos - 1 && aux.siguiente != null) {
            aux = aux.siguiente;
            i++;
        }
        if (aux.siguiente == null) {
            agregarFinal(dato);
        } else {
            NodoDoble<T> nuevo = new NodoDoble<>(dato);
            nuevo.siguiente = aux.siguiente;
            nuevo.anterior = aux;
            aux.siguiente.anterior = nuevo;
            aux.siguiente = nuevo;
        }
    }

    // 4. obtenerValorNodo
    public T obtenerValorNodo(int pos) {
        NodoDoble<T> n = obtenerNodo(pos);
        return (n != null) ? n.dato : null;
    }

    // 5. obtenerNodo
    public NodoDoble<T> obtenerNodo(int pos) {
        if (pos < 0) return null;
        NodoDoble<T> aux = cabeza;
        int i = 0;
        while (aux != null && i < pos) {
            aux = aux.siguiente;
            i++;
        }
        return aux;
    }

    // 6. obtenerPosicionNodo
    public int obtenerPosicionNodo(T dato) {
        NodoDoble<T> aux = cabeza;
        int i = 0;
        while (aux != null) {
            if (aux.dato.equals(dato)) return i;
            aux = aux.siguiente;
            i++;
        }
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
        } else {
            cabeza = cabeza.siguiente;
            cabeza.anterior = null;
        }
    }

    // 10. eliminarUltimo
    public void eliminarUltimo() {
        if (cola == null) return;
        if (cabeza == cola) {
            cabeza = cola = null;
        } else {
            cola = cola.anterior;
            cola.siguiente = null;
        }
    }

    // 11. eliminar por valor
    public void eliminar(T dato) {
        if (cabeza == null) return;
        if (cabeza.dato.equals(dato)) {
            eliminarPrimero(); return;
        }
        if (cola.dato.equals(dato)) {
            eliminarUltimo(); return;
        }
        NodoDoble<T> aux = cabeza;
        while (aux != null && !aux.dato.equals(dato)) {
            aux = aux.siguiente;
        }
        if (aux != null) {
            aux.anterior.siguiente = aux.siguiente;
            aux.siguiente.anterior = aux.anterior;
        }
    }

    // 12. modificarNodo
    public void modificarNodo(int pos, T nuevoDato) {
        NodoDoble<T> n = obtenerNodo(pos);
        if (n != null) n.dato = nuevoDato;
    }

    // 13. ordenarLista
    public void ordenarLista() {
        if (cabeza == null) return;
        boolean swapped;
        do {
            swapped = false;
            NodoDoble<T> p = cabeza;
            while (p != null && p.siguiente != null) {
                if (p.dato.compareTo(p.siguiente.dato) > 0) {
                    T tmp = p.dato;
                    p.dato = p.siguiente.dato;
                    p.siguiente.dato = tmp;
                    swapped = true;
                }
                p = p.siguiente;
            }
        } while (swapped);
    }

    // 14. imprimirLista
    public void imprimirLista() {
        if (cabeza == null) {
            System.out.println("ListaDoble: vacío");
            return;
        }
        StringBuilder sb = new StringBuilder();
        NodoDoble<T> aux = cabeza;
        while (aux != null) {
            sb.append(aux.dato).append(" <-> ");
            aux = aux.siguiente;
        }
        sb.append("null");
        System.out.println(sb.toString());
    }

    // 15. iterator
    public Iterator<T> iterator() {
        List<T> snapshot = new ArrayList<>();
        NodoDoble<T> aux = cabeza;
        while (aux != null) {
            snapshot.add(aux.dato);
            aux = aux.siguiente;
        }
        return snapshot.iterator();
    }

    // 16. borrarLista
    public void borrarLista() {
        cabeza = cola = null;
    }

    // método auxiliar: tamaño
    public int tamanio() {
        int c = 0;
        NodoDoble<T> aux = cabeza;
        while (aux != null) {
            c++;
            aux = aux.siguiente;
        }
        return c;
    }

}