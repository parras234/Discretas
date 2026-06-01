package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GraphModel {

    private int[][] adjacencyMatrix;
    private int size;

    public GraphModel(int[][] adjacencyMatrix) {
        setAdjacencyMatrix(adjacencyMatrix);
    }

    public void setAdjacencyMatrix(int[][] adjacencyMatrix) {
        validateMatrix(adjacencyMatrix);
        this.adjacencyMatrix = adjacencyMatrix;
        this.size = adjacencyMatrix.length;
    }

    public int[][] getAdjacencyMatrix() {
        return adjacencyMatrix;
    }

    public int getSize() {
        return size;
    }

    /**
     * Retorna la distancia mínima entre origen y destino.
     */
    public int getShortestDistance(int source, int destination) {
        DijkstraResult result = runDijkstra(source);
        return result.distances[destination];
    }

    /**
     * Retorna la ruta mínima como lista de vértices.
     */
    public List<Integer> getShortestPath(int source, int destination) {
        DijkstraResult result = runDijkstra(source);
        return buildPath(result.previous, source, destination);
    }

    /**
     * Retorna la ruta en formato String.
     */
    public String getShortestPathAsString(int source, int destination) {

        List<Integer> path = getShortestPath(source, destination);

        if (path.isEmpty()) {
            return "No existe una ruta.";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i));

            if (i < path.size() - 1) {
                sb.append(" -> ");
            }
        }

        return sb.toString();
    }

    /**
     * Ejecuta Dijkstra desde un vértice origen.
     */
    private DijkstraResult runDijkstra(int source) {

        validateVertex(source);

        int[] distances = new int[size];
        int[] previous = new int[size];
        boolean[] visited = new boolean[size];

        Arrays.fill(distances, Integer.MAX_VALUE);
        Arrays.fill(previous, -1);

        distances[source] = 0;

        for (int i = 0; i < size; i++) {

            int current = getMinimumDistanceVertex(distances, visited);

            if (current == -1) {
                break;
            }

            visited[current] = true;

            for (int neighbor = 0; neighbor < size; neighbor++) {

                if (hasConnection(current, neighbor)
                        && !visited[neighbor]
                        && distances[current] != Integer.MAX_VALUE) {

                    int newDistance =
                            distances[current] + adjacencyMatrix[current][neighbor];

                    if (newDistance < distances[neighbor]) {
                        distances[neighbor] = newDistance;
                        previous[neighbor] = current;
                    }
                }
            }
        }

        return new DijkstraResult(distances, previous);
    }

    /**
     * Busca el vértice no visitado con menor distancia.
     */
    private int getMinimumDistanceVertex(int[] distances, boolean[] visited) {

        int minDistance = Integer.MAX_VALUE;
        int minVertex = -1;

        for (int i = 0; i < size; i++) {

            if (!visited[i] && distances[i] < minDistance) {
                minDistance = distances[i];
                minVertex = i;
            }
        }

        return minVertex;
    }

    /**
     * Reconstruye la ruta a partir del vector previous.
     */
    private List<Integer> buildPath(int[] previous,
                                    int source,
                                    int destination) {

        List<Integer> path = new ArrayList<>();

        int current = destination;

        while (current != -1) {
            path.add(current);
            current = previous[current];
        }

        Collections.reverse(path);

        if (path.isEmpty() || path.get(0) != source) {
            return new ArrayList<>();
        }

        return path;
    }

    /**
     * Verifica si existe conexión entre dos vértices.
     */
    private boolean hasConnection(int from, int to) {

        return adjacencyMatrix[from][to] > 0
                && adjacencyMatrix[from][to] != Integer.MAX_VALUE;
    }

    /**
     * Valida la matriz.
     */
    private void validateMatrix(int[][] matrix) {

        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("La matriz no puede ser nula.");
        }

        int size = matrix.length;

        for (int[] row : matrix) {
            if (row.length != size) {
                throw new IllegalArgumentException(
                        "La matriz debe ser cuadrada.");
            }
        }
    }

    /**
     * Valida un vértice.
     */
    private void validateVertex(int vertex) {

        if (vertex < 0 || vertex >= size) {
            throw new IllegalArgumentException(
                    "Vértice fuera de rango.");
        }
    }

    /**
     * Clase interna para almacenar resultados.
     */
    private static class DijkstraResult {

        private final int[] distances;
        private final int[] previous;

        public DijkstraResult(int[] distances, int[] previous) {
            this.distances = distances;
            this.previous = previous;
        }
    }
}
