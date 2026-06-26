package arboles;

public class NodoArbolBB<E extends Comparable<E>>{
    private E info;
    private NodoArbolBB<E> izquierdo;
    private NodoArbolBB<E> derecho;
    private NodoArbolBB<E> parent;

    public NodoArbolBB(E info) {
        this.info = info;
        this.parent = null;
        this.izquierdo = null;
        this.derecho = null;
    }

    public E getInfo() {
        return info;
    }

    public void setInfo(E info) {
        this.info = info;
    }

    public NodoArbolBB<E> getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoArbolBB<E> izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoArbolBB<E> getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoArbolBB<E> derecho) {
        this.derecho = derecho;
    }

    public NodoArbolBB<E> getParent() {
        return parent;
    }

    public void setParent(NodoArbolBB<E> parent) {
        this.parent = parent;
    }

    public boolean isLeaf(){
        return izquierdo== null && derecho==null;
    }

    public boolean  isInternal (){
        return izquierdo !=null || derecho !=null;
    }

    @Override
    public String toString() {
        return "Nodo{" +
                "info=" + info.toString() +
                '}';
    }
}
