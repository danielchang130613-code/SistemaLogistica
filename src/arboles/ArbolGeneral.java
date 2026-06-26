package arboles;

import java.util.*;
import ubicacion.Ubicacion;

public class ArbolGeneral {
    private NodoArbolGeneral root;

    public ArbolGeneral(Ubicacion infoRaiz) {
        this.root = new NodoArbolGeneral(infoRaiz);
    }

    public ArbolGeneral(){
        this.root= null;
    }

    public NodoArbolGeneral getRoot() {
        return root;
    }

public int contarNodos() {
    return contarNodosRec(root);
}

private int contarNodosRec(NodoArbolGeneral nodo) {
    if (nodo == null) return 0;
    int count = 1;
    for (NodoArbolGeneral hijo : nodo.getHijos()) {
        count += contarNodosRec(hijo);
    }
    return count;
}


    public boolean insertar(String codigoPadre , Ubicacion infoHijo){
        NodoArbolGeneral padre= buscarNodoCodigo(codigoPadre);
        if(padre != null){
            NodoArbolGeneral hijo = new NodoArbolGeneral(infoHijo);
            padre.agregarHijo(hijo);
            return true;
        }
        return false;
    }


    public NodoArbolGeneral buscarNodoCodigo(String codigo){

        return buscarNodoCodigoRec(root, codigo);
    }

    private NodoArbolGeneral buscarNodoCodigoRec(NodoArbolGeneral actual , String codigo){
        if(actual==null)
            return null;
        if(actual.getCodigo().equals(codigo))
            return actual;
        for(NodoArbolGeneral hijo : actual.getHijos()){
            NodoArbolGeneral encontrado = buscarNodoCodigoRec(hijo, codigo);
            if(encontrado!= null){
                return encontrado;
            }

        }
        return null;
    }

    public List<NodoArbolGeneral> buscarNodosPorNombre(String nombre) {
        List<NodoArbolGeneral> resultados = new ArrayList<>();
        buscarNodosPorNombreRec(root, nombre, resultados);
        return resultados;
    }

    private void buscarNodosPorNombreRec(NodoArbolGeneral actual, String nombre,
                                         List<NodoArbolGeneral> resultados) {
        if (actual == null) return;
        if (actual.getNombre().equalsIgnoreCase(nombre)) {
            resultados.add(actual);
        }
        for (NodoArbolGeneral hijo : actual.getHijos()) {
            buscarNodosPorNombreRec(hijo, nombre, resultados);
        }
    }







    public List<Ubicacion> recorridoBFS() {
        System.out.print("Recorrido BFS: ");
        List<Ubicacion> result = new ArrayList<>();


        if (root == null) {
            System.out.println("Árbol vacío");
            return result;
        }

        Queue<NodoArbolGeneral> cola = new LinkedList<>();
        cola.add(root);

        while (!cola.isEmpty()) {

            NodoArbolGeneral nodoActual = cola.poll();
            result.add(nodoActual.getInfo());

            for (NodoArbolGeneral hijo : nodoActual.getHijos()) {
                cola.offer(hijo);
            }
        }
        return result;
    }

    public List<Ubicacion> recorridoDFS() {
        System.out.print("Recorrido DFS: ");
        List<Ubicacion> result = new ArrayList<>();
        dfsRec(root, result);
        return result;
    }

    private void dfsRec(NodoArbolGeneral nodo, List<Ubicacion> resultado) {
        if (nodo == null) return;
        resultado.add(nodo.getInfo());
        for (NodoArbolGeneral hijo : nodo.getHijos()) {
            dfsRec(hijo, resultado);
        }

    }

    public int getAltura() {
        return getAlturaRec(root);
    }

    private int getAlturaRec(NodoArbolGeneral nodo) {
        if (nodo == null || nodo.esHoja()) return 0;
        int maxAltura = 0;
        for (NodoArbolGeneral hijo : nodo.getHijos()) {
            maxAltura = Math.max(maxAltura, 1 + getAlturaRec(hijo));
        }
        return maxAltura;
    }


    public void mostrarEstructura() {
        mostrarEstructuraRec(root, 0);
    }

    private void mostrarEstructuraRec(NodoArbolGeneral nodo, int nivel) {
        if (nodo == null) return;
        String indentacion = "  ".repeat(nivel);
        System.out.println(indentacion + "└─ " + nodo);
        for (NodoArbolGeneral hijo : nodo.getHijos()) {
            mostrarEstructuraRec(hijo, nivel + 1);
        }
    }
}