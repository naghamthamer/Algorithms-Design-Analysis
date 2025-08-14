package algo_pro;

import java.util.Arrays;

public class DFS_unDunW {
    private static int time;

    // Constants to represent colors
    private static final int WHITE = 0; // unvisited
    private static final int GRAY = 1;  // visited but not fully explored
    private static final int BLACK = 2; // visited and fully explored

    public static void main(String[] args) {
        int numVertices = 6;

        // Creating an adjacency list to represent the undirected, unweighted graph
        int[][] adjList = new int[numVertices][];
        for (int i = 0; i < numVertices; i++) {
            adjList[i] = new int[0];
        }

        // Adding edges to the undirected, unweighted graph
        addEdge(adjList, 0, 1);
        addEdge(adjList, 0, 2);
        addEdge(adjList, 1, 3);
        addEdge(adjList, 2, 3);
        addEdge(adjList, 3, 4);
        addEdge(adjList, 4, 5);

        // Arrays to store the DFS traversal information
        int[] colors = new int[numVertices];
        int[] parents = new int[numVertices];
        int[] discoveryTimes = new int[numVertices];
        int[] finishTimes = new int[numVertices];

        // Initializing the arrays
        Arrays.fill(colors, WHITE);
        Arrays.fill(parents, -1);
        time = 0;

        // Perform DFS on the graph
        DFS(adjList, colors, parents, discoveryTimes, finishTimes);

        // Display the discovery time, finish time
        for (int u = 0; u < numVertices; u++) {
            System.out.println("Vertex " + u + ": Discovery Time = " + discoveryTimes[u] + ", Finish Time = " + finishTimes[u]);
        }
    }

    public static void DFS(int[][] adjList, int[] colors, int[] parents, int[] discoveryTimes, int[] finishTimes) {
        int numVertices = adjList.length; //calculates the number of vertices in the graph based on the length of the adjacency list.
        for (int u = 0; u < numVertices; u++) {
            if (colors[u] == WHITE) {
                DFS_visit(u, adjList, colors, parents, discoveryTimes, finishTimes);
            }
        }
    }

    public static void DFS_visit(int u, int[][] adjList, int[] colors, int[] parents, int[] discoveryTimes, int[] finishTimes) {
        colors[u] = GRAY; // Mark the vertex as gray (visited but not fully explored)
        time++;
        discoveryTimes[u] = time; // Record the discovery time of the vertex

       for (int i = 0; i < adjList[u].length; i++) {
            int v = adjList[u][i]; //Retrieves the current neighbor vertex v from the array adjList[u] using the loop variable i.
            if (colors[v] == WHITE) { // If the neighbor is unvisited
                parents[v] = u; // Set the parent of the neighbor
                DFS_visit(v, adjList, colors, parents, discoveryTimes, finishTimes); // Recursive call to explore the neighbor
            }
        }

        colors[u] = BLACK; // Mark the vertex as black (visited and fully explored)
        time++;
        finishTimes[u] = time; // Record the finish time of the vertex
    }

    public static void addEdge(int[][] adjList, int u, int v) {
        int[] updatedListU = Arrays.copyOf(adjList[u], adjList[u].length + 1);
        updatedListU[adjList[u].length] = v;
        adjList[u] = updatedListU;

        int[] updatedListV = Arrays.copyOf(adjList[v], adjList[v].length + 1);
        updatedListV[adjList[v].length] = u;
        adjList[v] = updatedListV;
    }
}

