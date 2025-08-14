package algo_pro;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class BFS_unDW {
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

        // Arrays to store the BFS traversal information
        int[] colors = new int[numVertices];
        int[] parents = new int[numVertices];
        int[] discoveryTimes = new int[numVertices];
        int[] finishTimes = new int[numVertices];

        // Initializing the arrays
        Arrays.fill(colors, WHITE);
        Arrays.fill(parents, -1);
        totalCost = 0; // Initialize total cost

        // Perform BFS on the graph
        BFS(adjList, colors, parents, discoveryTimes, finishTimes);

        // Display the discovery time, finish time, and total cost of each vertex
        for (int u = 0; u < numVertices; u++) {
            System.out.println("Vertex " + u + ": Discovery Time = " + discoveryTimes[u]);
        }
        System.out.println("Total Cost of Traversal: " + totalCost);
    }

    public static void BFS(Edge[][] adjList, int[] colors, int[] parents, int[] discoveryTimes, int[] finishTimes) {
        int numVertices = adjList.length;
        for (int u = 0; u < numVertices; u++) {
            if (colors[u] == WHITE) {
                BFS_visit(u, adjList, colors, parents, discoveryTimes, finishTimes);
            }
        }
    }

    public static void BFS_visit(int start, Edge[][] adjList, int[] colors, int[] parents, int[] discoveryTimes, int[] finishTimes) {
        Queue<Integer> queue = new ArrayDeque<>();
        int time = 0;

        queue.add(start);
        colors[start] = GRAY; // Mark the start node as gray
        discoveryTimes[start] = ++time;

        while (!queue.isEmpty()) {
            int u = queue.poll();

            for (Edge edge : adjList[u]) {
                int v = edge.destination;
                if (colors[v] == WHITE) { // If the neighbor is unvisited
                    colors[v] = GRAY; // Mark the neighbor as gray
                    parents[v] = u; // Set the parent of the neighbor
                    totalCost += edge.weight; // Add the weight to the total cost
                    discoveryTimes[v] = ++time; // Record the discovery time of the neighbor
                    queue.add(v); // Enqueue the neighbor for further exploration
                }
            }

            colors[u] = BLACK; // Mark the node as black (fully explored)
            finishTimes[u] = ++time; // Record the finish time of the node
        }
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
