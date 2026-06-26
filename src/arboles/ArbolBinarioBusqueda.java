package arboles;

import java.util.ArrayList;
import java.util.List;

public class ArbolBinarioBusqueda <E extends Comparable<E>>{
        NodoArbolBB<E> root;

        public ArbolBinarioBusqueda() {
            this.root = null;
        }


        public NodoArbolBB<E> getRoot(){
            return root;
        }

        public boolean isEmpty(){
            return root ==null;
        }


    public boolean isRoot(NodoArbolBB<E> nodo) {
        return nodo != null && nodo == root;
    }


    public boolean isLeaf(NodoArbolBB<E> nodo) {
        return nodo != null && nodo.isLeaf();
    }


    public boolean isInternal(NodoArbolBB<E> nodo) {
        return nodo != null && nodo.isInternal();
    }

    public boolean add(E info) {
        if (info == null) return false;
        if (isEmpty()) {
            root = new NodoArbolBB<>(info);
            return true;
        }
        return addRecursivo(info, root);
    }


    private boolean addRecursivo(E info, NodoArbolBB<E> actual) {
        int comparacion = info.compareTo(actual.getInfo());

        if (comparacion < 0) {
            if (actual.getIzquierdo() == null) {
                NodoArbolBB<E> nuevo = new NodoArbolBB<>(info);
                actual.setIzquierdo(nuevo);
                nuevo.setParent(actual);
                return true;
            } else {
                return addRecursivo(info, actual.getIzquierdo());
            }
        }
        else if (comparacion > 0) {
            if (actual.getDerecho() == null) {
                NodoArbolBB<E> nuevo = new NodoArbolBB<>(info);
                actual.setDerecho(nuevo);
                nuevo.setParent(actual);
                return true;
            } else {
                return addRecursivo(info, actual.getDerecho());
            }
        }
        else {
            System.out.println("El elememto" + info + "ya existe en el árbol");
            return false;
        }
    }

    public NodoArbolBB<E> buscarIterativo(E info) {
        NodoArbolBB<E> cursor = root;
        while (cursor != null && cursor.getInfo().compareTo(info) != 0) {
            cursor = (cursor.getInfo().compareTo(info) > 0)
                    ? cursor.getIzquierdo()
                    : cursor.getDerecho();
        }
        return cursor;
    }





    public boolean remove (E info){
            int cantidadAnterior = contarNodos();
            root= deleteNode(info , root);
            int cantidadNueva = contarNodos();
            return cantidadNueva < cantidadAnterior;
    }

    private NodoArbolBB<E> deleteNode(E info, NodoArbolBB<E> cursor) {
        if (cursor == null) return null;

        int comparacion = info.compareTo(cursor.getInfo());

        if (comparacion < 0) {
            cursor.setIzquierdo(deleteNode(info, cursor.getIzquierdo()));
            if (cursor.getIzquierdo() != null) cursor.getIzquierdo().setParent(cursor);
        }
        else if (comparacion > 0) {
            cursor.setDerecho(deleteNode(info, cursor.getDerecho()));
            if (cursor.getDerecho() != null) cursor.getDerecho().setParent(cursor);
        }
        else {


            if (cursor.getIzquierdo() == null && cursor.getDerecho() == null) {
                return null;
            }

            else if (cursor.getIzquierdo() == null) {
                if (cursor.getDerecho() != null) cursor.getDerecho().setParent(cursor.getParent());
                return cursor.getDerecho();
            }

            else if (cursor.getDerecho() == null) {
                if (cursor.getIzquierdo() != null) cursor.getIzquierdo().setParent(cursor.getParent());
                return cursor.getIzquierdo();
            }

            else {
                NodoArbolBB<E> sucesor = encontrarMinimo(cursor.getDerecho());
                cursor.setInfo(sucesor.getInfo());
                cursor.setDerecho(deleteNode(sucesor.getInfo(), cursor.getDerecho()));
                if (cursor.getDerecho() != null) cursor.getDerecho().setParent(cursor);
            }
        }
        return cursor;
    }

    private NodoArbolBB<E> encontrarMinimo(NodoArbolBB<E> nodo) {
        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }
        return nodo;
    }

    public boolean modifier (E newInfo, E oldInfo){
            NodoArbolBB<E> nodo = buscarIterativo(oldInfo);
            if (nodo == null){
                System.out.println("El nodo con la inromación" + oldInfo +"no existe");
                return false;
            }

            remove(oldInfo);
            add(newInfo);
            System.out.println("Nodo modificado correctamente de " + oldInfo+ "a" + newInfo);
        return true;
    }

    public int contarNodos() {
        return contarNodosRec(root);
    }

    private int contarNodosRec(NodoArbolBB<E> nodo) {
        if (nodo == null) return 0;
        return 1 + contarNodosRec(nodo.getIzquierdo()) + contarNodosRec(nodo.getDerecho());
    }

    public void mostrarArbol() {
        System.out.println("\n ÁRBOL BINARIO DE BÚSQUEDA");
        List<E> elementos = recorridoInOrden();
        for (E e : elementos) {
            System.out.println("  " + e);
        }
    }


    public List<E> recorridoInOrden() {
        System.out.print("Recorrido InOrden: ");
        List<E> result = new ArrayList<>();
        inOrdenRecursivo(root, result);
        return result;
    }

    private void inOrdenRecursivo(NodoArbolBB<E> nodo, List<E> result) {
        if(nodo==null)
            return;

        inOrdenRecursivo(nodo.getIzquierdo() , result);
        result.add(nodo.getInfo());
        inOrdenRecursivo(nodo.getDerecho(), result);
    }



    public List<E> recorridoPreOrden() {
        System.out.print("Recorrido PreOrden: ");
        List<E> result = new ArrayList<>();
        preOrdenRecursivo(root, result);
        return result;
    }

    private void preOrdenRecursivo(NodoArbolBB<E> nodo, List<E> result) {
        if(nodo==null)
            return;

        result.add(nodo.getInfo());
        preOrdenRecursivo(nodo.getIzquierdo() , result);
        preOrdenRecursivo(nodo.getDerecho(), result);
    }


    public List<E> recorridoPostOrden() {
        System.out.print("Recorrido PostOrden: ");
        List<E> result = new ArrayList<>();
        postOrdenRecursivo(root, result);
        return result;
    }

    private void postOrdenRecursivo(NodoArbolBB<E> nodo, List<E> result) {
        if(nodo==null)
            return;

        postOrdenRecursivo(nodo.getIzquierdo() , result);
        postOrdenRecursivo(nodo.getDerecho(), result);
        result.add(nodo.getInfo());


    }





}





