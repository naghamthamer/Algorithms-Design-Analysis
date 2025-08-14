package algo_pro;

import java.util.Arrays;

public class DFS_unDW {
    private static int time;
    private static int totalCost; // Variable to store the total cost

    static class Edge {
        int destination;
        int weight;

        public Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    // Constants to represent colors
    private static final int WHITE = 0; // unvisited
    private static final int GRAY = 1;  // visited but not fully explored
    private static final int BLACK = 2; // visited and fully explored

    public static void main(String[] args) {
        int numVertices = 6;

        // Creating an adjacency list to represent the graph with weighted edges
        Edge[][] adjList = new Edge[numVertices][];
        for (int i = 0; i < numVertices; i++) {
            adjList[i] = new Edge[0];
        }

        // Adding edges to the graph with weights/costs
        addEdge(adjList, 0, 1, 2);
        addEdge(adjList, 0, 2, 1);
        addEdge(adjList, 1, 3, 3);
        addEdge(adjList, 2, 3, 2);
        addEdge(adjList, 3, 4, 4);
        addEdge(adjList, 4, 5, 5);

        // Arrays to store the DFS traversal information
        int[] colors = new int[numVertices];
        int[] parents = new int[numVertices];
        int[] discoveryTimes = new int[numVertices];
        int[] finishTimes = new int[numVertices];

        // Initializing the arrays
        Arrays.fill(colors, WHITE);
        Arrays.fill(parents, -1);
        time = 0;
        totalCost = 0; // Initialize total cost

        // Perform DFS on the graph
        DFS(adjList, colors, parents, discoveryTimes, finishTimes);

        // Display the discovery time, finish time, and total cost of each vertex
        for (int u = 0; u < numVertices; u++) {
            System.out.println("Vertex " + u + ": Discovery Time = " + discoveryTimes[u] + ", Finish Time = " + finishTimes[u]);
        }
        System.out.println("Total Cost of Traversal: " + totalCost);
    }

    public static void DFS(Edge[][] adjList, int[] colors, int[] parents, int[] discoveryTimes, int[] finishTimes) {
        int numVertices = adjList.length;
        for (int u = 0; u < numVertices; u++) {
            if (colors[u] == WHITE) {
                DFS_visit(u, adjList, colors, parents, discoveryTimes, finishTimes);
            }
        }
    }

    public static void DFS_visit(int u, Edge[][] adjList, int[] colors, int[] parents, int[] discoveryTimes, int[] finishTimes) {
        colors[u] = GRAY; // Mark the vertex as gray (visited but not fully explored)
        time++;
        discoveryTimes[u] = time; // Record the discovery time of the vertex

       for (int i = 0; i < adjList[u].length; i++) {
        Edge edge = adjList[u][i];
        int v = edge.destination;
        if (colors[v] == WHITE) { // If the neighbor is unvisited
        parents[v] = u; // Set the parent of the neighbor
        totalCost += edge.weight; // Add the weight to the total cost
        DFS_visit(v, adjList, colors, parents, discoveryTimes, finishTimes); // Recursive call to explore the neighbor
    }
}
        colors[u] = BLACK; // Mark the vertex as black (visited and fully explored)
        time++;
        finishTimes[u] = time; // Record the finish time of the vertex
    }

    public static void addEdge(Edge[][] adjList, int u, int v, int weight) {
        Edge[] updatedListU = Arrays.copyOf(adjList[u], adjList[u].length + 1);
        updatedListU[adjList[u].length] = new Edge(v, weight);
        adjList[u] = updatedListU;

        Edge[] updatedListV = Arrays.copyOf(adjList[v], adjList[v].length + 1);
        updatedListV[adjList[v].length] = new Edge(u, weight);
        adjList[v] = updatedListV;
    }
}
