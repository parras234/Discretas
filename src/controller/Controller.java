package controller;

import model.GraphModel;
import viewer.View;

public class Controller {

    private View viewer;
    private GraphModel graph;

    public Controller() {
        viewer = new View();
    }

    public void run() {

        int option;

        do {

            option = showMenu();

            switch (option) {

                case 1:
                    createGraph();
                    break;

                case 2:
                    showMatrix();
                    break;

                case 3:
                    findShortestPath();
                    break;

                case 4:
                    findShortestDistance();
                    break;

                case 0:
                    viewer.showMessage("Programa finalizado.");
                    break;

                default:
                    viewer.showMessage("Opción inválida.");
            }

        } while (option != 0);
    }

    private int showMenu() {

        viewer.showMessage("\n===== MENÚ =====");
        viewer.showMessage("1. Crear grafo");
        viewer.showMessage("2. Mostrar matriz");
        viewer.showMessage("3. Ruta más corta");
        viewer.showMessage("4. Distancia mínima");
        viewer.showMessage("0. Salir");

        return viewer.readInt("Seleccione una opción: ");
    }

    private void createGraph() {

        int vertexSize = viewer.readInt("Ingrese el número de vértices: ");

        // ✅ La matriz de adyacencia es siempre cuadrada: N x N
        int[][] matrix = new int[vertexSize][vertexSize];

        viewer.showMessage("\nIngrese los pesos de la matriz.");
        viewer.showMessage("Use 0 si no existe conexión, o el peso si existe.");

        for (int i = 0; i < vertexSize; i++) {
            for (int j = 0; j < vertexSize; j++) {

                if (i == j) {
                    matrix[i][j] = 0; // Diagonal principal siempre 0
                    continue;
                }

                int value = viewer.readInt("Peso [" + i + "][" + j + "]: ");

                // ✅ -1 representa "sin conexión" → Integer.MAX_VALUE internamente
                matrix[i][j] = (value == -1) ? Integer.MAX_VALUE : value;
            }
        }

        graph = new GraphModel(matrix);
        viewer.showMessage("\nGrafo creado correctamente.");
    }

    private void showMatrix() {

        if (graph == null) {
            viewer.showMessage(
                    "Primero debe crear un grafo.");
            return;
        }

        int[][] matrix = graph.getAdjacencyMatrix();

        viewer.showMessage("\nMATRIZ DE ADYACENCIA");

        for (int[] row : matrix) {

            StringBuilder line = new StringBuilder();

            for (int value : row) {

                if (value == Integer.MAX_VALUE) {
                    line.append("∞\t");
                } else {
                    line.append(value).append("\t");
                }
            }

            viewer.showMessage(line.toString());
        }
    }

    private void findShortestPath() {

        if (graph == null) {
            viewer.showMessage("Primero debe crear un grafo.");
            return;
        }

        int source = viewer.readInt("Vértice origen: ");
        int destination = viewer.readInt("Vértice destino: ");

        try {
            String path = graph.getShortestPathAsString(source, destination);
            viewer.showMessage("\nRuta mínima: " + path);

        } catch (IllegalArgumentException e) {
            viewer.showMessage("\nError: " + e.getMessage()
                    + " El grafo tiene vértices del 0 al "
                    + (graph.getSize() - 1) + ".");
        }
    }

    private void findShortestDistance() {

        if (graph == null) {
            viewer.showMessage("Primero debe crear un grafo.");
            return;
        }

        int source = viewer.readInt("Vértice origen: ");
        int destination = viewer.readInt("Vértice destino: ");

        try {
            int distance = graph.getShortestDistance(source, destination);

            if (distance == Integer.MAX_VALUE) {
                viewer.showMessage("\nNo existe una ruta entre los vértices.");
            } else {
                viewer.showMessage("\nDistancia mínima: " + distance);
            }

        } catch (IllegalArgumentException e) {
            viewer.showMessage("\nError: " + e.getMessage()
                    + " El grafo tiene vértices del 0 al "
                    + (graph.getSize() - 1) + ".");
        }
    }
}