
package algo_pro;
import java.util.Scanner;

public class adjMDunW {
    private int[][] adjMatrix;
    private int numVertices;

    public adjMDunW(int numVertices) {
        this.numVertices = numVertices;
        adjMatrix = new int[numVertices + 1][numVertices + 1];
    }

    public void addEdge(int source, int destination) {
        adjMatrix[source][destination] = 1; // 1 represents the existence of a directed edge
    }

    public void printGraph() {
        System.out.println("Adjacency directed unweighted matrix:");
        for (int i = 1; i <= numVertices; i++) {
            for (int j = 1; j <= numVertices; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int numVertices = scanner.nextInt();
        
        adjMDunW graph = new adjMDunW(numVertices);

        System.out.print("Enter the number of edges: ");
        int numEdges = scanner.nextInt();
         
        for (int i = 1; i <= numEdges; i++) {
            System.out.print("Enter the source for edge " + i + ": ");
            int source = scanner.nextInt();

            System.out.print("Enter the destination for edge " + i + ": ");
            int destination = scanner.nextInt();

            graph.addEdge(source, destination);
        }
        graph.printGraph();
    }
}

 //       graph.addEdge(1, 2);
 //       graph.addEdge(1, 4);
 //       graph.addEdge(1, 3);
 //       graph.addEdge(2, 3);
 //       graph.addEdge(2, 5);
 //       graph.addEdge(3, 5);
 //       graph.addEdge(3, 2);
 //       graph.addEdge(3, 1);
 //       graph.addEdge(4, 1);
 //       graph.addEdge(4, 2);
 //       graph.addEdge(5, 2);
 //       graph.addEdge(5, 3);
