package algo_pro;

import java.util.Scanner;

public class warshalls {
    private int vertices;
    private int[][] adjacencyMatrix;

    public warshalls(int vertices) {
        this.vertices = vertices;
        this.adjacencyMatrix = new int[vertices][vertices];
    }

    public void addEdge(int source, int destination) {
        adjacencyMatrix[source - 1][destination - 1] = 1; // for 0
    }

   public void warshall() {
        int[][] reachMatrix = new int[vertices][vertices];

        // Copy the original adjacency matrix to reachMatrix
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                reachMatrix[i][j] = adjacencyMatrix[i][j];
            }
        }

        // Update reachMatrix using Warshall's algorithm
        for (int k = 0; k < vertices; k++) {
            for (int i = 0; i < vertices; i++) {
                for (int j = 0; j < vertices; j++) {
                    reachMatrix[i][j] = (reachMatrix[i][j] != 0) || ((reachMatrix[i][k] != 0) && (reachMatrix[k][j] != 0)) ? 1 : 0;
                }
            }
        }

        // Print the final result
        System.out.println("\nFinal Transitive Closure Matrix:");
        printTransitiveClosure(reachMatrix);
    }

    private void printTransitiveClosure(int[][] reachMatrix) {
        System.out.println("Transitive Closure Matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(reachMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int vertices = scanner.nextInt();

        warshalls warshall = new warshalls(vertices);

        System.out.print("Enter the number of edges: ");
        int numEdges = scanner.nextInt();

        for (int i = 0; i < numEdges; i++) {
            System.out.print("Enter the source for edge " + (i + 1) + ": ");
            int source = scanner.nextInt();

            System.out.print("Enter the destination for edge " + (i + 1) + ": ");
            int destination = scanner.nextInt();

            warshall.addEdge(source, destination);
        }

        warshall.warshall();
        scanner.close();
    }
}








// all R 
/*   package algo_pro;

import java.util.Scanner;

public class warshalls {
    private int vertices;
    private int[][] adjacencyMatrix;

    public warshalls(int vertices) {
        this.vertices = vertices;
        this.adjacencyMatrix = new int[vertices][vertices];
    }

    public void addEdge(int source, int destination) {
        adjacencyMatrix[source - 1][destination - 1] = 1; // for 0
    }

   public void warshall() {
        int[][] reachMatrix = new int[vertices][vertices];

        // Copy the original adjacency matrix to reachMatrix
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                reachMatrix[i][j] = adjacencyMatrix[i][j];
            }
        }

        // Update reachMatrix using Warshall's algorithm
        for (int k = 0; k < vertices; k++) {
            for (int i = 0; i < vertices; i++) {
                for (int j = 0; j < vertices; j++) {
                    reachMatrix[i][j] = (reachMatrix[i][j] != 0) || ((reachMatrix[i][k] != 0) && (reachMatrix[k][j] != 0)) ? 1 : 0;
                }
            }

            // Print the intermediate matrix after each iteration
            System.out.println("\nIntermediate Matrix after iteration " + (k + 1) + ":");
            printTransitiveClosure(reachMatrix);
        }

        // Final result
        System.out.println("\nFinal Transitive Closure Matrix:");
        printTransitiveClosure(reachMatrix);
    }

    private void printTransitiveClosure(int[][] reachMatrix) {
        System.out.println("Transitive Closure Matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(reachMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int vertices = scanner.nextInt();

        warshalls warshall = new warshalls(vertices);

        System.out.print("Enter the number of edges: ");
        int numEdges = scanner.nextInt();

        for (int i = 0; i < numEdges; i++) {
            System.out.print("Enter the source for edge " + (i + 1) + ": ");
            int source = scanner.nextInt();

            System.out.print("Enter the destination for edge " + (i + 1) + ": ");
            int destination = scanner.nextInt();

            warshall.addEdge(source, destination);
        }

        warshall.warshall();
        scanner.close();
    }
}  




//..................................
/*package algo_pro;

public class warshalls {
    private int vertices;
    private int[][] adjacencyMatrix;

    public warshalls(int vertices) {
        this.vertices = vertices;
        this.adjacencyMatrix = new int[vertices][vertices];
    }

    public void addEdge(int source, int destination) {
        adjacencyMatrix[source][destination] = 1;
    }

    public void warshall() {
        int[][] reachMatrix = new int[vertices][vertices];

        // Copy the original adjacency matrix to reachMatrix
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                reachMatrix[i][j] = adjacencyMatrix[i][j];
            }
        }

        // Update reachMatrix using Warshall's algorithm
        for (int k = 0; k < vertices; k++) {
            for (int i = 0; i < vertices; i++) {
                for (int j = 0; j < vertices; j++) {
                    reachMatrix[i][j] = (reachMatrix[i][j] != 0) || ((reachMatrix[i][k] != 0) && (reachMatrix[k][j] != 0)) ? 1 : 0;
                }
            }
        }

        printTransitiveClosure(reachMatrix);
    }

    private void printTransitiveClosure(int[][] reachMatrix) {
        System.out.println("Transitive Closure Matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(reachMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int vertices = 4;
        warshalls warshall = new warshalls(vertices);

        warshall.addEdge(0, 1);
        warshall.addEdge(0, 2);
        warshall.addEdge(1, 2);
        warshall.addEdge(2, 0);
        warshall.addEdge(2, 3);
        warshall.addEdge(3, 3);

        warshall.warshall();
    }
}

*/ 
