package arboles;

import java.util.LinkedList;
import java.util.Queue;

public class ArbolBinarioBusqueda {
    private Nodo raiz;

    public ArbolBinarioBusqueda() { raiz = null; }
    public boolean estaVacio() { return raiz == null; }

    public void agregar(int dato) { raiz = agregarRec(raiz, dato); }
    private Nodo agregarRec(Nodo n, int dato) {
        if (n == null) return new Nodo(dato);
        if (dato < n.dato) n.izq = agregarRec(n.izq, dato);
        else if (dato > n.dato) n.der = agregarRec(n.der, dato);
        return n;
    }

    public String inorden() { StringBuilder sb = new StringBuilder(); inordenRec(raiz, sb); return sb.toString().trim(); }
    private void inordenRec(Nodo n, StringBuilder sb) {
        if (n != null) { inordenRec(n.izq, sb); sb.append(n.dato).append(" "); inordenRec(n.der, sb); }
    }

    public String postorden() { StringBuilder sb = new StringBuilder(); postordenRec(raiz, sb); return sb.toString().trim(); }
    private void postordenRec(Nodo n, StringBuilder sb) {
        if (n != null) { postordenRec(n.izq, sb); postordenRec(n.der, sb); sb.append(n.dato).append(" "); }
    }

    public String preorden() { StringBuilder sb = new StringBuilder(); preordenRec(raiz, sb); return sb.toString().trim(); }
    private void preordenRec(Nodo n, StringBuilder sb) {
        if (n != null) { sb.append(n.dato).append(" "); preordenRec(n.izq, sb); preordenRec(n.der, sb); }
    }

    public boolean existe(int dato) { return existeRec(raiz, dato); }
    private boolean existeRec(Nodo n, int dato) {
        if (n == null) return false;
        if (dato == n.dato) return true;
        return dato < n.dato ? existeRec(n.izq, dato) : existeRec(n.der, dato);
    }

    public int obtenerPeso() { return pesoRec(raiz); }
    private int pesoRec(Nodo n) {
        if (n == null) return 0;
        return 1 + pesoRec(n.izq) + pesoRec(n.der);
    }

    public int obtenerAltura() { return alturaRec(raiz); }
    private int alturaRec(Nodo n) {
        if (n == null) return 0;
        return 1 + Math.max(alturaRec(n.izq), alturaRec(n.der));
    }

    public int obtenerNivel(int dato) { return nivelRec(raiz, dato, 1); }
    private int nivelRec(Nodo n, int dato, int nivel) {
        if (n == null) return -1;
        if (dato == n.dato) return nivel;
        return dato < n.dato ? nivelRec(n.izq, dato, nivel + 1) : nivelRec(n.der, dato, nivel + 1);
    }

    public int contarHojas() { return hojasRec(raiz); }
    private int hojasRec(Nodo n) {
        if (n == null) return 0;
        if (n.izq == null && n.der == null) return 1;
        return hojasRec(n.izq) + hojasRec(n.der);
    }

    public int obtenerMenor() {
        if (estaVacio()) throw new RuntimeException("Árbol vacío");
        Nodo n = raiz;
        while (n.izq != null) n = n.izq;
        return n.dato;
    }

    public String imprimirAmplitud() {
        if (estaVacio()) return "(vacío)";
        StringBuilder sb = new StringBuilder();
        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();
            sb.append(actual.dato).append(" ");
            if (actual.izq != null) cola.add(actual.izq);
            if (actual.der != null) cola.add(actual.der);
        }
        return sb.toString().trim();
    }

    public void eliminar(int dato) { raiz = eliminarRec(raiz, dato); }
    private Nodo eliminarRec(Nodo n, int dato) {
        if (n == null) return null;
        if (dato < n.dato) n.izq = eliminarRec(n.izq, dato);
        else if (dato > n.dato) n.der = eliminarRec(n.der, dato);
        else {
            if (n.izq == null) return n.der;
            if (n.der == null) return n.izq;
            Nodo sucesor = n.der;
            while (sucesor.izq != null) sucesor = sucesor.izq;
            n.dato = sucesor.dato;
            n.der = eliminarRec(n.der, sucesor.dato);
        }
        return n;
    }

    public int obtenerNodoMayor() {
        if (estaVacio()) throw new RuntimeException("Árbol vacío");
        Nodo n = raiz;
        while (n.der != null) n = n.der;
        return n.dato;
    }

    public int obtenerNodoMenor() { return obtenerMenor(); }

    public void borrarArbol() { raiz = null; }

    public Nodo getRaiz() { return raiz; }
}
