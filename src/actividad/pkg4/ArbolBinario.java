/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad.pkg4;

/**
 *
 * @author ricar
 */
public class ArbolBinario<T extends Comparable<T>> {

    private Nodo<T> raiz;

    public ArbolBinario() {
        raiz = null;
    }

    // ----------------------------
    // INSERTAR
    // ----------------------------
    public void insertar(T dato) {
        raiz = insertarRec(raiz, dato);
    }

    private Nodo<T> insertarRec(Nodo<T> nodo, T dato) {
        if (nodo == null) {
            return new Nodo<>(dato);
        }

        if (dato.compareTo(nodo.getDato()) < 0) {
            nodo.setIzquierda(insertarRec(nodo.getIzquierda(), dato));
        } else if (dato.compareTo(nodo.getDato()) > 0) {
            nodo.setDerecha(insertarRec(nodo.getDerecha(), dato));
        }

        return nodo;
    }

    // ----------------------------
    // BUSCAR
    // ----------------------------
    public boolean buscar(T dato) {
        return buscarRec(raiz, dato);
    }

    private boolean buscarRec(Nodo<T> nodo, T dato) {
        if (nodo == null) return false;

        if (dato.compareTo(nodo.getDato()) == 0) return true;

        if (dato.compareTo(nodo.getDato()) < 0)
            return buscarRec(nodo.getIzquierda(), dato);
        else
            return buscarRec(nodo.getDerecha(), dato);
    }

    // ----------------------------
    // ELIMINAR
    // ----------------------------
    public void eliminar(T dato) {
        raiz = eliminarRec(raiz, dato);
    }

    private Nodo<T> eliminarRec(Nodo<T> nodo, T dato) {
        if (nodo == null) return null;

        if (dato.compareTo(nodo.getDato()) < 0) {
            nodo.setIzquierda(eliminarRec(nodo.getIzquierda(), dato));
        } else if (dato.compareTo(nodo.getDato()) > 0) {
            nodo.setDerecha(eliminarRec(nodo.getDerecha(), dato));
        } else {
            // Caso 1: Sin hijos
            if (nodo.getIzquierda() == null && nodo.getDerecha() == null) {
                return null;
            }
            // Caso 2: Un hijo
            else if (nodo.getIzquierda() == null) {
                return nodo.getDerecha();
            }
            else if (nodo.getDerecha() == null) {
                return nodo.getIzquierda();
            }
            // Caso 3: Dos hijos
            else {
                Nodo<T> sucesor = minValor(nodo.getDerecha());
                nodo.setDato(sucesor.getDato());
                nodo.setDerecha(eliminarRec(nodo.getDerecha(), sucesor.getDato()));
            }
        }
        return nodo;
    }

    private Nodo<T> minValor(Nodo<T> nodo) {
        while (nodo.getIzquierda() != null) {
            nodo = nodo.getIzquierda();
        }
        return nodo;
    }

    // ----------------------------
    // RECORRIDOS
    // ----------------------------
    public void preorden() {
        preordenRec(raiz);
        System.out.println();
    }

    private void preordenRec(Nodo<T> nodo) {
        if (nodo != null) {
            System.out.print(nodo.getDato() + " ");
            preordenRec(nodo.getIzquierda());
            preordenRec(nodo.getDerecha());
        }
    }

    public void inorden() {
        inordenRec(raiz);
        System.out.println();
    }

    private void inordenRec(Nodo<T> nodo) {
        if (nodo != null) {
            inordenRec(nodo.getIzquierda());
            System.out.print(nodo.getDato() + " ");
            inordenRec(nodo.getDerecha());
        }
    }

    public void postorden() {
        postordenRec(raiz);
        System.out.println();
    }

    private void postordenRec(Nodo<T> nodo) {
        if (nodo != null) {
            postordenRec(nodo.getIzquierda());
            postordenRec(nodo.getDerecha());
            System.out.print(nodo.getDato() + " ");
        }
    }
}
