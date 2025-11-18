package Domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * ListaSimple.java
 * Contiene la implementación de:
 * - NodoSimple<T> (clase package-private)
 * - public class ListaSimple<T extends Comparable<T>>
 *
 * Métodos implementados:
 * 1. agregarInicio
 * 2. agregarFinal
 * 3. agregar (por posición)
 * 4. obtenerValorNodo (por índice)
 * 5. obtenerNodo (devuelve nodo)
 * 6. obtenerPosicionNodo (por valor)
 * 7. indiceValido
 * 8. estaVacia
 * 9. eliminarPrimero
 * 10. eliminarUltimo
 * 11. eliminar (por valor)
 * 12. modificarNodo (por índice)
 * 13. ordenarLista
 * 14. imprimirLista
 * 15. iterator (retorna Iterator<T>)
 * 16. borrarLista
 *
 * Extra:
 * - invertirContenido() (inversión recursiva sin estructuras auxiliares)
 */

// NodoSimple (package-private)
class NodoSimple<T> {
    T dato;
    NodoSimple<T> siguiente;

    NodoSimple(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

// Clase pública
public class ListaSimple<T extends Comparable<T>> {
    private NodoSimple<T> cabeza;

    public ListaSimple() {
        this.cabeza = null;
    }

    // 1. agregarInicio
    public void agregarInicio(T dato) {
        NodoSimple<T> nuevo = new NodoSimple<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    // 2. agregarFinal
    public void agregarFinal(T dato) {
        NodoSimple<T> nuevo = new NodoSimple<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }
        NodoSimple<T> aux = cabeza;
        while (aux.siguiente != null) aux = aux.siguiente;
        aux.siguiente = nuevo;
    }

    // 3. agregar en posición (si pos <= 0 se agrega al inicio; si pos mayor al tamaño se agrega al final)
    public void agregar(T dato, int pos) {
        if (pos <= 0 || cabeza == null) {
            agregarInicio(dato);
            return;
        }
        NodoSimple<T> aux = cabeza;
        int i = 0;
        while (i < pos - 1 && aux.siguiente != null) {
            aux = aux.siguiente;
            i++;
        }
        NodoSimple<T> nuevo = new NodoSimple<>(dato);
        nuevo.siguiente = aux.siguiente;
        aux.siguiente = nuevo;
    }

    // 4. obtenerValorNodo (por índice)
    public T obtenerValorNodo(int pos) {
        NodoSimple<T> n = obtenerNodo(pos);
        return (n != null) ? n.dato : null;
    }

    // 5. obtenerNodo (devuelve nodo, o null si no existe)
    public NodoSimple<T> obtenerNodo(int pos) {
        if (pos < 0) return null;
        NodoSimple<T> aux = cabeza;
        int i = 0;
        while (aux != null && i < pos) {
            aux = aux.siguiente;
            i++;
        }
        return aux;
    }

    // 6. obtenerPosicionNodo (por valor, primera aparición; -1 si no existe)
    public int obtenerPosicionNodo(T dato) {
        NodoSimple<T> aux = cabeza;
        int i = 0;
        while (aux != null) {
            if (aux.dato.equals(dato)) return i;
            aux = aux.siguiente; i++;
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
        if (cabeza != null) cabeza = cabeza.siguiente;
    }

    // 10. eliminarUltimo
    public void eliminarUltimo() {
        if (cabeza == null) return;
        if (cabeza.siguiente == null) {
            cabeza = null; return;
        }
        NodoSimple<T> aux = cabeza;
        while (aux.siguiente.siguiente != null) aux = aux.siguiente;
        aux.siguiente = null;
    }

    // 11. eliminar por valor (primera aparición)
    public void eliminar(T dato) {
        if (cabeza == null) return;
        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.siguiente; return;
        }
        NodoSimple<T> aux = cabeza;
        while (aux.siguiente != null && !aux.siguiente.dato.equals(dato)) aux = aux.siguiente;
        if (aux.siguiente != null) aux.siguiente = aux.siguiente.siguiente;
    }

    // 12. modificarNodo (por índice)
    public void modificarNodo(int pos, T nuevoDato) {
        NodoSimple<T> n = obtenerNodo(pos);
        if (n != null) n.dato = nuevoDato;
    }

    // 13. ordenarLista (bubble / intercambio de datos)
    public void ordenarLista() {
        if (cabeza == null) return;
        boolean swapped;
        do {
            swapped = false;
            NodoSimple<T> p = cabeza;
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
            System.out.println("ListaSimple: vacío");
            return;
        }
        StringBuilder sb = new StringBuilder();
        NodoSimple<T> aux = cabeza;
        while (aux != null) {
            sb.append(aux.dato).append(" -> ");
            aux = aux.siguiente;
        }
        sb.append("null");
        System.out.println(sb.toString());
    }

    // 15. iterator (devuelve Iterator<T> sobre snapshot para evitar concurrencia accidental)
    public Iterator<T> iterator() {
        List<T> snapshot = new ArrayList<>();
        NodoSimple<T> aux = cabeza;
        while (aux != null) {
            snapshot.add(aux.dato);
            aux = aux.siguiente;
        }
        return snapshot.iterator();
    }

    // 16. borrarLista
    public void borrarLista() {
        cabeza = null;
    }

    // método auxiliar: tamanio
    public int tamanio() {
        int c = 0;
        NodoSimple<T> aux = cabeza;
        while (aux != null) {
            c++; aux = aux.siguiente;
        }
        return c;
    }

    // Extra: invertirContenido recursivo (sin usar estructuras auxiliares)
    public void invertirContenido() {
        cabeza = invertirRec(cabeza, null);
    }

    private NodoSimple<T> invertirRec(NodoSimple<T> actual, NodoSimple<T> anterior) {
        if (actual == null) return anterior;
        NodoSimple<T> siguiente = actual.siguiente;
        actual.siguiente = anterior;
        return invertirRec(siguiente, actual);
    }

}
