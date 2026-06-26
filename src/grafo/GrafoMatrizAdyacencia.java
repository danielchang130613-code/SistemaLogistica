package grafo;
import java.util.*;

public class GrafoMatrizAdyacencia {
    private List<String> vertices;
    private int [][] matrizAdyacencia;
    private boolean dirigido;
    private boolean ponderado;
    private int capacidadMxm;


    public GrafoMatrizAdyacencia(int capacidadMxm, boolean dirigido, boolean ponderado) {
        if (capacidadMxm <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0");
        }
        this.capacidadMxm = capacidadMxm;
        this.vertices = new ArrayList<>();
        this.matrizAdyacencia = new int[capacidadMxm][capacidadMxm];
        this.dirigido = dirigido;
        this.ponderado = ponderado;

        for (int i = 0; i < capacidadMxm; i++) {
            for (int j = 0; j < capacidadMxm; j++) {
                if (ponderado) {
                    matrizAdyacencia[i][j] = (i == j) ? 0 : Integer.MAX_VALUE;
                } else {
                    matrizAdyacencia[i][j] = 0;
                }
            }
        }
    }

    public GrafoMatrizAdyacencia(int capacidadMxm, boolean dirigido) {
        this(capacidadMxm, dirigido, false);
    }


    public GrafoMatrizAdyacencia(int capacidadMxm) {
        this(capacidadMxm, false, false);
    }




   public boolean insertarVertice(String vertice){
        if(vertices.size() >= capacidadMxm){
            return false;
        }
       if(vertices.contains(vertice)){
           return false;
       }
       vertices.add(vertice);
       return true;
    }


    public boolean eliminarVertice(String vertice) {
        int pos = vertices.indexOf(vertice);
        if (pos == -1) return false;

        vertices.remove(pos);


        for (int i = pos; i < vertices.size(); i++) {
            for (int j = 0; j < capacidadMxm; j++) {
                matrizAdyacencia[i][j] = matrizAdyacencia[i + 1][j];
            }
        }


        for (int j = 0; j < capacidadMxm; j++) {
            matrizAdyacencia[vertices.size()][j] = 0;
        }


        for (int i = 0; i < vertices.size() + 1; i++) {
            for (int j = pos; j < vertices.size(); j++) {
                matrizAdyacencia[i][j] = matrizAdyacencia[i][j + 1];
            }
        }


        for (int i = 0; i < capacidadMxm; i++) {
            matrizAdyacencia[i][vertices.size()] = 0;
        }

        return true;
    }

public String getVertice (int pos){
        if(pos< 0 ||pos>= vertices.size() )
            return null;
        return vertices.get(pos);
}

public int getPosicion(String vertice){
        return vertices.indexOf(vertice);
}


public List<String> getVertices(){
        return new ArrayList<>(vertices);
}
 public int getNumVertices(){
        return vertices.size();
 }

public boolean existeVertice(String vertice){
        return vertices.contains(vertice);
}


public boolean insertarArco(String origen, String destino, double peso){
        int posOrigen = vertices.indexOf(origen);
        int posDestino =vertices.indexOf(destino);
        if(posOrigen==-1 || posDestino == -1 )
            return false;
        if(ponderado){
            matrizAdyacencia[posOrigen][posDestino] = (int)peso;
        }else{
            matrizAdyacencia[posOrigen][posDestino] =1;
        }
    if (!dirigido) {
        if (ponderado) {
            matrizAdyacencia[posDestino][posOrigen] = (int) peso;
        } else {
            matrizAdyacencia[posDestino][posOrigen] = 1;
        }
    }
    return true;
}

public boolean insertarArco(String origen, String destino){

        return insertarArco(origen, destino, 1);
}
    public boolean eliminarArco(String origen, String destino) {
        int posOrigen = vertices.indexOf(origen);
        int posDestino = vertices.indexOf(destino);

        if (posOrigen == -1 || posDestino == -1) return false;

        if (ponderado) {
            matrizAdyacencia[posOrigen][posDestino] = Integer.MAX_VALUE;
        } else {
            matrizAdyacencia[posOrigen][posDestino] = 0;
        }

        if (!dirigido) {
            if (ponderado) {
                matrizAdyacencia[posDestino][posOrigen] = Integer.MAX_VALUE;
            } else {
                matrizAdyacencia[posDestino][posOrigen] = 0;
            }
        }
        return true;
    }
    public boolean existeArco(String origen, String destino) {
        int posOrigen = vertices.indexOf(origen);
        int posDestino = vertices.indexOf(destino);
        if (posOrigen == -1 || posDestino == -1) return false;

        if (ponderado) {
            return matrizAdyacencia[posOrigen][posDestino] != Integer.MAX_VALUE &&
                    matrizAdyacencia[posOrigen][posDestino] != 0;
        } else {
            return matrizAdyacencia[posOrigen][posDestino] != 0;
        }
    }
    public int getPeso(String origen, String destino) {
        int posOrigen = vertices.indexOf(origen);
        int posDestino = vertices.indexOf(destino);
        if (posOrigen == -1 || posDestino == -1) return -1;
        return matrizAdyacencia[posOrigen][posDestino];
    }

    public List<String> getAdyacentes(String vertice) {
        int pos = vertices.indexOf(vertice);
        if (pos == -1) return new ArrayList<>();

        List<String> adyacentes = new ArrayList<>();
        for (int i = 0; i < vertices.size(); i++) {
            if (ponderado) {
                if (matrizAdyacencia[pos][i] != Integer.MAX_VALUE &&
                        matrizAdyacencia[pos][i] != 0) {
                    adyacentes.add(vertices.get(i));
                }
            } else {
                if (matrizAdyacencia[pos][i] != 0) {
                    adyacentes.add(vertices.get(i));
                }
            }
        }
        return adyacentes;
    }


    public int getGrado(String vertice) {
        int pos = vertices.indexOf(vertice);
        if (pos == -1) return 0;

        if (dirigido) {

            int gradoEntrada = 0;
            int gradoSalida = 0;

            for (int i = 0; i < vertices.size(); i++) {
                if (ponderado) {
                    if (matrizAdyacencia[i][pos] != Integer.MAX_VALUE && matrizAdyacencia[i][pos] != 0) {
                        gradoEntrada++;
                    }
                    if (matrizAdyacencia[pos][i] != Integer.MAX_VALUE && matrizAdyacencia[pos][i] != 0) {
                        gradoSalida++;
                    }
                } else {
                    if (matrizAdyacencia[i][pos] != 0) gradoEntrada++;
                    if (matrizAdyacencia[pos][i] != 0) gradoSalida++;
                }
            }
            return gradoEntrada + gradoSalida;
        } else {
            return getAdyacentes(vertice).size();
        }
    }

    public List<String> bfs(String inicio) {
        List<String> resultado = new ArrayList<>();
        if (!existeVertice(inicio)) return resultado;

        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();

        visitados.add(inicio);
        cola.add(inicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            resultado.add(actual);

            List<String> adyacentes = getAdyacentes(actual);
            for (String vecino : adyacentes) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
        return resultado;
    }


    public List<String> dfs(String inicio) {
        List<String> resultado = new ArrayList<>();
        if (!existeVertice(inicio)) return resultado;

        Set<String> visitados = new HashSet<>();
        dfsRecursivo(inicio, visitados, resultado);
        return resultado;
    }

    private void dfsRecursivo(String actual, Set<String> visitados, List<String> resultado) {
        visitados.add(actual);
        resultado.add(actual);

        List<String> adyacentes = getAdyacentes(actual);
        for (String vecino : adyacentes) {
            if (!visitados.contains(vecino)) {
                dfsRecursivo(vecino, visitados, resultado);
            }
        }
    }

    public static class DijkstraResult {
        private List<String> path;
        private int totalDistance;
        private boolean found;
        private String error;

        public DijkstraResult(List<String> path, int totalDistance) {
            this.path = path;
            this.totalDistance = totalDistance;
            this.found = true;
            this.error = null;
        }

        public DijkstraResult(String error) {
            this.error = error;
            this.path = new ArrayList<>();
            this.totalDistance = 0;
            this.found = false;
        }

        public boolean hasPath() { return found; }
        public List<String> getPath() { return path; }
        public int getTotalDistance() { return totalDistance; }
        public String getError() { return error; }

        public void print() {
            if (!found) {
                System.out.println("❌ " + error);
            } else {
                System.out.printf("✅ Ruta más corta: %s (%d km)%n",
                        String.join(" → ", path), totalDistance);
            }
        }
    }






    public DijkstraResult dijkstra(String origen, String destino) {
        
        if (!ponderado) {
            return new DijkstraResult("Dijkstra solo funciona con grafos ponderados");
        }

        int idxOrigen = vertices.indexOf(origen);
        int idxDestino = vertices.indexOf(destino);

        if (idxOrigen == -1) {
            return new DijkstraResult("Origen no existe: " + origen);
        }
        if (idxDestino == -1) {
            return new DijkstraResult("Destino no existe: " + destino);
        }

        int n = vertices.size();

        int[] dist = new int[n];           
        int[] prev = new int[n];           
        boolean[] visitado = new boolean[n]; 

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[idxOrigen] = 0;
        for (int i = 0; i < n; i++) {
           
           
            int u = -1;
            int minDist = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (!visitado[j] && dist[j] < minDist) {
                    minDist = dist[j];
                    u = j;
                }
            }

            
            if (u == -1) break;

            
            visitado[u] = true;

           
            for (int v = 0; v < n; v++) {
               
                if (!visitado[v] && matrizAdyacencia[u][v] != Integer.MAX_VALUE) {

                   
                    int nuevaDist = dist[u] + matrizAdyacencia[u][v];
                    if (nuevaDist < dist[v]) {
                        dist[v] = nuevaDist;
                        prev[v] = u;
                    }
                }
            }
        }

     

        
        if (dist[idxDestino] == Integer.MAX_VALUE) {
            return new DijkstraResult("No existe camino entre " + origen + " y " + destino);
        }

     
        List<String> path = new ArrayList<>();
        int actual = idxDestino;
        while (actual != -1) {
            path.add(0, vertices.get(actual));
            actual = prev[actual];
        }

        return new DijkstraResult(path, dist[idxDestino]);
    }

    public void imprimirMatriz() {
        System.out.println("Matriz de Adyacencia");
        System.out.print("   ");
        for (int i = 0; i < vertices.size(); i++) {
            System.out.printf("%-6s", vertices.get(i));
        }
        System.out.println();

        for (int i = 0; i < vertices.size(); i++) {
            System.out.printf("%-5s", vertices.get(i));
            for (int j = 0; j < vertices.size(); j++) {
                int valor = matrizAdyacencia[i][j];
                String mostrar;
                if (ponderado && valor == Integer.MAX_VALUE) {
                    mostrar = "...";
                } else if (!ponderado && valor == 0) {
                    mostrar = "0";
                } else {
                    mostrar = String.valueOf(valor);
                }
                System.out.printf("%-6s", mostrar);
            }
            System.out.println();
        }
    }
    public void mostrarMatriz() {
        imprimirMatriz();
    }


    public boolean isEmpty() {
        return vertices.isEmpty();
    }


    public boolean esPonderado() {
        return ponderado;
    }


    public boolean esDirigido() {
        return dirigido;
    }



}
