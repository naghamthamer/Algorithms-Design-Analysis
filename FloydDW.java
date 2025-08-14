package algo_pro;

import java.util.Scanner;

public class FloydDW {
    private int vertices;
    private int[][] adjacencyMatrix;

    public FloydDW(int vertices) {
        this.vertices = vertices;
        this.adjacencyMatrix = new int[vertices][vertices];
    }

    public void addEdge(int source, int destination, int weight) {
        adjacencyMatrix[source - 1][destination - 1] = weight;
    }

    public void applyAlgorithm() {
        int[][] dist = new int[vertices][vertices];

        // Copy the original adjacency matrix to dist
        for (int i = 0; i < vertices; i++) {
            System.arraycopy(adjacencyMatrix[i], 0, dist[i], 0, vertices);
        }

        // Initialize the diagonal with 0 and other values with infinity
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (i != j && dist[i][j] == 0) {
                    dist[i][j] = Integer.MAX_VALUE;
                }
            }
        }

        // Update dist using Floyd-Warshall algorithm
        for (int k = 0; k < vertices; k++) {
            for (int i = 0; i < vertices; i++) {
                for (int j = 0; j < vertices; j++) {
                    if (dist[i][k] != Integer.MAX_VALUE && dist[k][j] != Integer.MAX_VALUE) {
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    }
                }
            }
        }

        // Print the final result
        System.out.println("\nFinal Shortest Paths (Directed) Matrix:");
        printResult(dist, "Final Shortest Paths (Directed)");
    }

    private void printResult(int[][] result, String title) {
        System.out.println(title + " Matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (result[i][j] == Integer.MAX_VALUE) {
                    System.out.print("INF ");
                } else {
                    System.out.print(result[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int vertices = scanner.nextInt();

        FloydDW directedGraph = new FloydDW(vertices);

        System.out.print("Enter the number of edges for directed graph: ");
        int numDirectedEdges = scanner.nextInt();
        for (int i = 0; i < numDirectedEdges; i++) {
            System.out.print("Enter source for directed edge " + (i + 1) + ": ");
            int source = scanner.nextInt();
            System.out.print("Enter destination for directed edge " + (i + 1) + ": ");
            int destination = scanner.nextInt();
            System.out.print("Enter weight for directed edge " + (i + 1) + ": ");
            int weight = scanner.nextInt();
            directedGraph.addEdge(source, destination, weight);
        }

        directedGraph.applyAlgorithm();
    }
}







// all R
/*  package algo_pro;

import java.util.Scanner;


public class FloydDW {
    private int vertices;
    private int[][] adjacencyMatrix;

    public FloydDW(int vertices) {
        this.vertices = vertices;
        this.adjacencyMatrix = new int[vertices][vertices];
    }

    public void addEdge(int source, int destination, int weight) {
        adjacencyMatrix[source - 1][destination - 1] = weight;
    }

    public void applyAlgorithm() {
        int[][] dist = new int[vertices][vertices];

        // Copy the original adjacency matrix to dist
        for (int i = 0; i < vertices; i++) {
            System.arraycopy(adjacencyMatrix[i], 0, dist[i], 0, vertices);
        }

        // Initialize the diagonal with 0 and other values with infinity
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (i != j && dist[i][j] == 0) {
                    dist[i][j] = Integer.MAX_VALUE;
                }
            }
        }

        // Update dist using Floyd-Warshall algorithm
    for (int k = 0; k < vertices; k++) {
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (dist[i][k] != Integer.MAX_VALUE && dist[k][j] != Integer.MAX_VALUE) {
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }

        // Print the intermediate matrix after each iteration
        System.out.println("\nIntermediate Matrix after iteration " + (k + 1) + ":");
        printResult(dist, "Intermediate Shortest Paths (Directed)");
    }

    // Final result
    System.out.println("\nFinal Shortest Paths (Directed) Matrix:");
    printResult(dist, "Final Shortest Paths (Directed)");
}

    private void printResult(int[][] result, String title) {
        System.out.println(title + " Matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (result[i][j] == Integer.MAX_VALUE) {
                    System.out.print("INF ");
                } else {
                    System.out.print(result[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int vertices = scanner.nextInt();

        FloydDW directedGraph = new FloydDW(vertices);

        System.out.print("Enter the number of edges for directed graph: ");
        int numDirectedEdges = scanner.nextInt();
        for (int i = 0; i < numDirectedEdges; i++) {
            System.out.print("Enter source for directed edge " + (i + 1) + ": ");
            int source = scanner.nextInt();
            System.out.print("Enter destination for directed edge " + (i + 1) + ": ");
            int destination = scanner.nextInt();
            System.out.print("Enter weight for directed edge " + (i + 1) + ": ");
            int weight = scanner.nextInt();
            directedGraph.addEdge(source, destination, weight);
        }

        directedGraph.applyAlgorithm();

    }
}
*/