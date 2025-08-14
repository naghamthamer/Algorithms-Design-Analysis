
package algo_pro;

import java.util.Scanner;

public class adjMDW {
    private int[][] adjMatrix;
    private int numVertices;
    private static final int INFINITY = 100; // Define a constant for infinity

    public adjMDW(int numVertices) {
        this.numVertices = numVertices;
        adjMatrix = new int[numVertices + 1][numVertices + 1];
        initializeMatrix();
    }
    
       private void initializeMatrix() {
        for (int i = 1; i <= numVertices; i++) {
            for (int j = 1; j <= numVertices; j++) {
                adjMatrix[i][j] = INFINITY;
            }
        }
    }

  public void addEdge(int source, int destination, int weight) {
        if (weight == 100) {
            weight = INFINITY; // Set weight to infinity
        }
        adjMatrix[source][destination] = weight;
        // For a directed graph, you don't add the reverse edge
    }


   public void printGraph() {
        System.out.println("Adjacency directed weighted matrix:");
        for (int i = 1; i <= numVertices; i++) {
            for (int j = 1; j <= numVertices; j++) {
                int weight = adjMatrix[i][j];
                System.out.print(weight == INFINITY ? "100 " : weight + " ");
            }
            System.out.println();
        }
    }

       public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of vertices: ");
        int numVertices = scanner.nextInt();
        
        System.out.print("Enter the number of edges: ");
        int numEdges = scanner.nextInt();

        adjMunDW graph = new adjMunDW(numVertices);

        for (int i = 1; i <= numEdges; i++) {
            System.out.print("Enter the source for edge " + i + ": ");
            int source = scanner.nextInt();

            System.out.print("Enter the destination for edge " + i + ": ");
            int destination = scanner.nextInt();

            System.out.print("Enter the weight for edge " + i + " (or enter 100 for no weight): ");
            int weight = scanner.nextInt();
            
            graph.addEdge(source, destination, weight);
        }

        graph.printGraph();
    }
}
    //    graph.addEdge(1, 2, 3);
    //    graph.addEdge(1, 4, 5);
    //    graph.addEdge(1, 3, 2);
    //    graph.addEdge(2, 3, 1);
    //    graph.addEdge(2, 5, 4);
    //    graph.addEdge(3, 5, 6);
    //    graph.addEdge(3, 2, 7);
    //    graph.addEdge(3, 1, 8);
    //    graph.addEdge(4, 1, 2);
    //    graph.addEdge(4, 2, 4);
    //    graph.addEdge(5, 2, 1);
    //    graph.addEdge(5, 3, 3);


