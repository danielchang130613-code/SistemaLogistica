package Main;

import arboles.*;
import grafo.GrafoMatrizAdyacencia;
import ubicacion.Ubicacion;
import java.util.*;


public class SistemaLogistica {
    private ArbolGeneral arbolJerarquia;
    private ArbolBinarioBusqueda<Ubicacion> indiceUbicaciones;
    private GrafoMatrizAdyacencia grafoConexiones;

    public SistemaLogistica() {
        Ubicacion root = new Ubicacion("CUB", "Cuba","Pais");
        this.arbolJerarquia=new ArbolGeneral(root);
        this.indiceUbicaciones= new ArbolBinarioBusqueda<>();
        this.grafoConexiones= new GrafoMatrizAdyacencia(50,false, true);

       indiceUbicaciones.add(root);
       grafoConexiones.insertarVertice("CUB");


    }
    public ArbolGeneral getArbolJerarquia() {
    return arbolJerarquia;
}

public ArbolBinarioBusqueda<Ubicacion> getIndiceUbicaciones() {
    return indiceUbicaciones;
}

public GrafoMatrizAdyacencia getGrafoConexiones() {
    return grafoConexiones;
}

public int contarUbicaciones() {
    return arbolJerarquia.contarNodos();
}

    public boolean agregarUbicacion(String codigoPadre, String codigo, String nombre, String tipo) {
        Ubicacion nueva = new Ubicacion(codigo, nombre, tipo);

        boolean exito = arbolJerarquia.insertar(codigoPadre, nueva);
        if (!exito) {
            System.out.println(" Error: No se encontró el padre con código '" + codigoPadre + "'");
            return false;
        }
        indiceUbicaciones.add(nueva);


        if (tipo.equals("ALMACEN") || tipo.equals("TIENDA")) {
            grafoConexiones.insertarVertice(codigo);
        }

        System.out.println(" Ubicación agregada: [" + codigo + "] " + nombre + " (" + tipo + ")");
        return true;
    }

    public void mostrarJerarquia() {
        arbolJerarquia.mostrarEstructura();
    }

    public void recorridoDFSArbol() {
        System.out.println("\n RECORRIDO DFS DEL ÁRBOL GENERAL ");
        List<Ubicacion> resultado = arbolJerarquia.recorridoDFS();
        for (Ubicacion u : resultado) {
            System.out.println("  " + u);
        }
    }

    public void recorridoBFSArbol() {
        System.out.println("\n RECORRIDO BFS DEL ÁRBOL GENERAL ");
        List<Ubicacion> resultado = arbolJerarquia.recorridoBFS();
        for (Ubicacion u : resultado) {
            System.out.println("  " + u);
        }
    }

    public Ubicacion buscarPorCodigo(String codigo) {
        Ubicacion clave = new Ubicacion(codigo, "", "");
        NodoArbolBB<Ubicacion> nodo = indiceUbicaciones.buscarIterativo(clave);
        if (nodo != null) {
            System.out.println("Encontrado: " + nodo.getInfo());
            return nodo.getInfo();
        } else {
            System.out.println(" No encontrado: " + codigo);
            return null;
        }
    }

    public void listarUbicacionesOrdenadas() {
        System.out.println("\nUBICACIONES ORDENADAS POR CÓDIGO ");
        List<Ubicacion> ubicaciones = indiceUbicaciones.recorridoInOrden();
        for (Ubicacion u : ubicaciones) {
            System.out.println("  " + u);
        }
    }






    public boolean agregarConexion(String codigoOrigen, String codigoDestino, double distanciaKm) {

        Ubicacion origen = buscarPorCodigo(codigoOrigen);
        Ubicacion destino = buscarPorCodigo(codigoDestino);

        if (origen == null || destino == null) {
            System.out.println(" No se pudo agregar la conexión");
            return false;
        }

        grafoConexiones.insertarArco(codigoOrigen, codigoDestino, distanciaKm);
        System.out.printf("Conexión: %s ↔ %s (%.1f km)%n",
                origen.getNombre(), destino.getNombre(), distanciaKm);
        return true;
    }

    public void mostrarMatrizConexiones() {
        grafoConexiones.mostrarMatriz();
    }


    public void recorridoBFSGrafo(String inicio) {
        System.out.println("\n=== BFS EN EL GRAFO desde " + inicio + " ===");
        List<String> resultado = grafoConexiones.bfs(inicio);
        for (String cod : resultado) {
            Ubicacion u = buscarPorCodigo(cod);
            String nombre = (u != null) ? u.getNombre() : cod;
            System.out.println("  " + nombre);
        }
    }


    public void recorridoDFSGrafo(String inicio) {
        System.out.println("\n=== DFS EN EL GRAFO desde " + inicio + " ===");
        List<String> resultado = grafoConexiones.dfs(inicio);
        for (String cod : resultado) {
            Ubicacion u = buscarPorCodigo(cod);
            String nombre = (u != null) ? u.getNombre() : cod;
            System.out.println("  " + nombre);
        }
    }

    public void calcularRutaDistribucion(String codigoOrigen, String codigoDestino) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("CÁLCULO DE RUTA DE DISTRIBUCIÓN");
        System.out.println("=".repeat(60));

        // PASO 1: Buscar las ubicaciones en el ABB
        Ubicacion origen = null;
        Ubicacion destino = null;

        // Buscar origen
        NodoArbolBB<Ubicacion> nodoOrigen = indiceUbicaciones.buscarIterativo(
                new Ubicacion(codigoOrigen, "", ""));
        if (nodoOrigen == null) {
            System.out.println(" Origen no encontrado: " + codigoOrigen);
            return;
        }
        origen = nodoOrigen.getInfo();

        // Buscar destino
        NodoArbolBB<Ubicacion> nodoDestino = indiceUbicaciones.buscarIterativo(
                new Ubicacion(codigoDestino, "", ""));
        if (nodoDestino == null) {
            System.out.println(" Destino no encontrado: " + codigoDestino);
            return;
        }
        destino = nodoDestino.getInfo();

        // Mostrar información
        System.out.println(" Origen: [" + origen.getCodigo() + "] " + origen.getNombre());
        System.out.println(" Destino: [" + destino.getCodigo() + "] " + destino.getNombre());


        System.out.println("\n Contexto en la jerarquía:");
        NodoArbolGeneral nodoArbolOrigen = arbolJerarquia.buscarNodoCodigo(codigoOrigen);
        if (nodoArbolOrigen != null) {
            System.out.print("   " + origen.getNombre() + " está en: ");
            mostrarCaminoJerarquico(nodoArbolOrigen);
            System.out.println();
        }


        GrafoMatrizAdyacencia.DijkstraResult resultado = grafoConexiones.dijkstra(
                codigoOrigen, codigoDestino);


        if (resultado.hasPath()) {
            System.out.println("\n RUTA ÓPTIMA ENCONTRADA:");
            List<String> caminoCodigos = resultado.getPath();
            for (int i = 0; i < caminoCodigos.size(); i++) {
                String cod = caminoCodigos.get(i);
                Ubicacion u = buscarPorCodigo(cod);
                String nombre = (u != null) ? u.getNombre() : cod;
                if (i == caminoCodigos.size() - 1) {
                    System.out.print("[" + cod + "] " + nombre);
                } else {
                    System.out.print("[" + cod + "] " + nombre + " → ");
                }
            }
            System.out.printf("\n Distancia total: %.1f km%n", resultado.getTotalDistance());
        } else {
            System.out.println("\n " + resultado.getError());
        }
    }


    private void mostrarCaminoJerarquico(NodoArbolGeneral nodo) {
        if (nodo == null) return;
        if (nodo.getPadre() != null) {
            mostrarCaminoJerarquico(nodo.getPadre());
            System.out.print(" → ");
        }
        System.out.print(nodo.getNombre());
    }

 public boolean modificarUbicacion(String codigoActual, String nuevoCodigo, 
                                  String nuevoNombre, String nuevoTipo) {
    
    Ubicacion clave = new Ubicacion(codigoActual, "", "");
    NodoArbolBB<Ubicacion> nodoABB = indiceUbicaciones.buscarIterativo(clave);
    
    if (nodoABB == null) {
        System.out.println(" Ubicación no encontrada: " + codigoActual);
        return false;
    }
    
    Ubicacion ubicacion = nodoABB.getInfo();
    NodoArbolGeneral nodoArbol = arbolJerarquia.buscarNodoCodigo(codigoActual);
    
    if (nodoArbol == null) {
        System.out.println(" Ubicación no encontrada en el árbol");
        return false;
    }
    
   
    if (nuevoCodigo != null && !nuevoCodigo.trim().isEmpty() && !nuevoCodigo.equals(codigoActual)) {
        Ubicacion claveNueva = new Ubicacion(nuevoCodigo, "", "");
        if (indiceUbicaciones.buscarIterativo(claveNueva) != null) {
            System.out.println(" El código '" + nuevoCodigo + "' ya existe");
            return false;
        }
    }
    
    
    String codigoAnterior = ubicacion.getCodigo();
    String nombreAnterior = ubicacion.getNombre();
    String tipoAnterior = ubicacion.getTipos();
    
   
    if (nuevoCodigo != null && !nuevoCodigo.trim().isEmpty()) {
        ubicacion.setCodigo(nuevoCodigo);
        nodoArbol.getInfo().setCodigo(nuevoCodigo);
    }
    
    if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
        ubicacion.setNombre(nuevoNombre);
        nodoArbol.getInfo().setNombre(nuevoNombre);
    }
    
    if (nuevoTipo != null && !nuevoTipo.trim().isEmpty()) {
        ubicacion.setTipos(nuevoTipo);
        nodoArbol.getInfo().setTipos(nuevoTipo);
    }
    
  
    if (nuevoCodigo != null && !nuevoCodigo.trim().isEmpty() && !nuevoCodigo.equals(codigoAnterior)) {
        
        if (grafoConexiones.existeVertice(codigoAnterior)) {
            
            List<String> vertices = grafoConexiones.getVertices();
            List<String[]> conexiones = new ArrayList<>();
            
           
            for (String v : vertices) {
                if (!v.equals(codigoAnterior)) {
                    int peso = grafoConexiones.getPeso(codigoAnterior, v);
                    if (peso > 0 && peso != Integer.MAX_VALUE) {
                        conexiones.add(new String[]{v, String.valueOf(peso)});
                    }
                }
            }
            
          
            grafoConexiones.eliminarVertice(codigoAnterior);
            
            
            grafoConexiones.insertarVertice(nuevoCodigo);
            
            
            for (String[] conexion : conexiones) {
                String destino = conexion[0];
                double peso = Double.parseDouble(conexion[1]);
                grafoConexiones.insertarArco(nuevoCodigo, destino, peso);
            }
        }
    }
    
   
    System.out.println("Ubicación modificada:");
    System.out.println("   Código: " + codigoAnterior + " → " + 
                      (nuevoCodigo != null && !nuevoCodigo.trim().isEmpty() ? nuevoCodigo : codigoAnterior));
    System.out.println("   Nombre: " + nombreAnterior + " → " + 
                      (nuevoNombre != null && !nuevoNombre.trim().isEmpty() ? nuevoNombre : nombreAnterior));
    System.out.println("   Tipo: " + tipoAnterior + " → " + 
                      (nuevoTipo != null && !nuevoTipo.trim().isEmpty() ? nuevoTipo : tipoAnterior));
    
    return true;
}
    
   public boolean modificarConexion(String origen, String destino, double nuevaDistancia) {
    
    if (!grafoConexiones.existeVertice(origen)) {
        System.out.println(" Origen no existe: " + origen);
        return false;
    }
    
    if (!grafoConexiones.existeVertice(destino)) {
        System.out.println(" Destino no existe: " + destino);
        return false;
    }
    
 
    if (!grafoConexiones.existeArco(origen, destino)) {
        System.out.println(" La conexión no existe: " + origen + " ↔ " + destino);
        return false;
    }
    
    
    if (nuevaDistancia <= 0) {
        System.out.println(" La distancia debe ser mayor a 0");
        return false;
    }
    
  
    grafoConexiones.eliminarArco(origen, destino);
    grafoConexiones.insertarArco(origen, destino, nuevaDistancia);
    
    
    System.out.printf(" Conexión modificada: %s ↔ %s (%.1f km)%n",
                      origen, destino, (double) nuevaDistancia);
    return true;
}
    
    
    
    
    
    
    
    
}
