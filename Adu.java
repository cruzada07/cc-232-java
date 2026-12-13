
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Adu {
    interface Graph{
        int nVertices();
        void addEdge(int source, int destination);
        void removeEdge(int source, int destination);
        boolean hasEdge(int source, int destination);
        List<Integer> outEdges(int vertex);
        int outDegree(int vertex);
    }

    static class AdjacencyListGraph implements Graph{
        private final List<List<Integer>> adjacency;
        AdjacencyListGraph(int vertices){
            if(vertices<0){
                throw new IllegalArgumentException("El numero de verices no puede ser negativo");
            }
            adjacency = new ArrayList<>(vertices);
            for(int i=0; i<vertices; i++){
                adjacency.add(new ArrayList<>());
            }
        }
        public int nVertices(){
            return adjacency.size();
        }

        private void checkVertex(int vertex){   //este vertex existe?
            if(vertex < 0 || vertex>=nVertices()){
                throw new IndexOutOfBoundsException("Vertice fuera de rango: " + vertex);
            }
        }

        public void addEdge(int source, int destination){
            if(!hasEdge(source, destination)){
                adjacency.get(source).add(destination);
            }
        }

        public void removeEdge(int source, int destination){
            checkVertex(source);
            checkVertex(destination);
            adjacency.get(source).remove(Integer.valueOf(destination));
        }

        public boolean hasEdge(int source, int destination){
            checkVertex(source);
            checkVertex(destination);
            return adjacency.get(source).contains(destination);
        }
        /*
        public List<Integer> outEdges(int vertex){
            checkVertex(vertex);
            return new ArrayList<>(adjacency.get(vertex));  //Usa el 3er constructor de ArrayList
        }
        */

        public List<Integer> outEdges(int vertex){
            checkVertex(vertex);
            return Collections.unmodifiableList(adjacency.get(vertex));
        }

        public int outDegree(int vertex){
            return outEdges(vertex).size();
        }
    }

    /*
        int nVertices();
        void addEdge(int source, int destination);
        void removeEdge(int source, int destination);
        boolean hasEdge(int source, int destination);
        List<Integer> outEdges(int vertex);
        int outDegree(int vertex);
 */

    static class AdjacencyMatrixGraph implements Graph{
        private final boolean[][] matrix;

        AdjacencyMatrixGraph(int vertices){
            if(vertices<0){
                throw new IllegalArgumentException("El numero de vertices no puede ser negativo");
            }
            matrix = new boolean[vertices][vertices];
        }

        public int nVertices(){
            return matrix.length;
        }

        private void checkVertex(int vertex){
            if(vertex < 0 || vertex >= matrix.length){
                throw new IndexOutOfBoundsException("El indice esta fuera de rango");
            }
        }

        public void addEdge(int source, int destination){
            if(!hasEdge(source, destination)){
                matrix[source][destination] = true;
            }
        }

        public void removeEdge(int source, int destination){
            if(hasEdge(source, destination)){
                matrix[source][destination] = false;
            }
        }

        public boolean hasEdge(int source, int destination){
            checkVertex(source);
            checkVertex(destination);
            return matrix[source][destination];
        }

        public List<Integer> outEdges(int vertex){
            checkVertex(vertex);
            List<Integer> result = new ArrayList<>(vertex);
            for(int destination = 0; destination<nVertices(); destination++){
                if(matrix[vertex][destination]) result.add(destination);
            }
            return result;
        }

        public int outDegree(int vertex){
            //checkVertex(vertex);      Java lo hace por su cuenta
            int degree=0;
            for(boolean bol : matrix[vertex]){
                if(bol) degree++;
            }
            return degree;
        }

    }


    public static void main(String[] args) {
        Graph listGraph = new AdjacencyListGraph(5);
        Graph matrixGraph = new AdjacencyMatrixGraph(5);
        try {
            for (Graph graph : new Graph[] {listGraph, matrixGraph}) {
                graph.addEdge(0, 1);
                graph.addEdge(0, 3);
                graph.addEdge(3, 4);
                System.out.println("vecinos de 0=" + graph.outEdges(0) + " (esperado: [1, 3])");
                System.out.println("grado de salida de 0=" + graph.outDegree(0) + " (esperado: 2)");
            }
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
    }
}
