
package algo_pro;

import java.util.Scanner;

public class adjMunDunW {
    private int[][] adjMatrix;
    private int numVertices;

    public adjMunDunW(int numVertices) {
        this.numVertices = numVertices;
        adjMatrix = new int[numVertices+1][numVertices+1];//know it will start from 1 not 0
    }

    public void addEdge(int source, int destination) { //(a,b)!=(b,a)
        adjMatrix[source][destination] = 1;
        adjMatrix[destination][source] = 1; // For an undirected graph
    }

    public void printGraph() {
        System.out.println("Adjacency undirected unweighted matrix:");
        for (int i = 1; i < numVertices; i++) {
            for (int j = 1; j < numVertices; j++) {
                System.out.print(adjMatrix[i][j] + " "); //i=row j=col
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
            System.out.print("Enter vertex 1 for edge " + i + ": ");
            int vertex1 = scanner.nextInt();

            System.out.print("Enter vertex 2 for edge " + i + ": ");
            int vertex2 = scanner.nextInt();

            graph.addEdge(vertex1, vertex2);
        }
        graph.printGraph();
    }
}
                  //(row,col)
//        graph.addEdge(1, 2);
//        graph.addEdge(1, 4);
//        graph.addEdge(1, 3);
//        graph.addEdge(2, 3);
//        graph.addEdge(2, 5);
//        graph.addEdge(3, 5);
//        graph.addEdge(3, 2);
//        graph.addEdge(3, 1);
//        graph.addEdge(4, 1);
//        graph.addEdge(4, 2);
//        graph.addEdge(5, 2);
//        graph.addEdge(5, 3);

//        graph.printGraph();

