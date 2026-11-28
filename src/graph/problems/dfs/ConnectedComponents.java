package graph.problems.dfs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//LeetCode 323: Connected Components in an Undirected Graph

/*
Given an undirected graph(the graph may contain one or more components) represented by an adjacency list adj[][],
return number of connected components. OR
return all the connected components in any order.

Input: adj[][] = [[2, 3], [2], [0, 1], [0], [5], [4]]
Output: [[0, 1, 2, 3], [4, 5]]  ... count = 2

Explanation: There are 2 different connected components. They are {0, 1, 2, 3} and {4, 5}.

Input: adj[][] = [[1, 2], [0, 2], [0, 1, 3, 4], [2], [2]]
Output: [0, 1, 2, 3, 4]    ... count = 1
Explanation: There is a single component, i.e., {0, 1, 2, 3, 4}.

* */
public class ConnectedComponents {

    // problem 1: number of connected components

    // Adjacency list to represent the graph
    private List<Integer>[] adjacencyList;

    // Boolean array to track visited nodes
    private boolean[] visited;

    /**
     * Counts the number of connected components in an undirected graph
     * @param n Number of nodes in the graph (0 to n-1)
     * @param edges Array of edges where each edge is [node1, node2]
     * @return Number of connected components
     */
    public int countComponents(int n, int[][] edges) {

        // Initialize the adjacency list for n nodes
        adjacencyList = new List[n];
        visited = new boolean[n];

        // Create an empty ArrayList for each node
        Arrays.setAll(adjacencyList, index -> new ArrayList<>());

        // Build the undirected graph by adding edges in both directions
        for (int[] edge : edges) {
            int nodeA = edge[0];
            int nodeB = edge[1];
            adjacencyList[nodeA].add(nodeB);
            adjacencyList[nodeB].add(nodeA);
        }

        // Count connected components by performing DFS from each unvisited node
        int componentCount = 0;

        for(int node = 0; node < n; node++){
            // If DFS returns 1, we found a new component
            componentCount += dfs(node);
        }
        return componentCount;
    }

    /**
     * Depth-first search to explore all nodes in a connected component
     * @param currentNode The current node being explored
     * @return 1 if this node starts a new component, 0 if already visited
     */
    private int dfs(int currentNode) {
        // If node is already visited, it's part of an existing component
        if (visited[currentNode]) {
            return 0;
        }

        // Mark current node as visited
        visited[currentNode] = true;

        // Recursively visit all adjacent nodes
        for (int neighbor : adjacencyList[currentNode]) {
            dfs(neighbor);
        }

        // Return 1 to indicate we found a new component
        return 1;
    }

    // problem 2 : find connected components

    private static void dfs(ArrayList<ArrayList<Integer>> adj,
        boolean[] visited, int s, ArrayList<Integer> res) {
        visited[s] = true;
        res.add(s);

        // Recursively visit all adjacent
        // vertices that are not visited yet
        for (int i : adj.get(s)) {
            if (!visited[i]) {
                dfs(adj, visited, i, res);
            }
        }
    }

    public static ArrayList<ArrayList<Integer>> getConnectedComponents(ArrayList<ArrayList<Integer>> adj) {
        boolean[] visited = new boolean[adj.size()];
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();

        // Loop through all vertices
        // to handle all components
        for (int i = 0; i < adj.size(); i++) {
            if (!visited[i]) {
                ArrayList<Integer> component = new ArrayList<>();
                dfs(adj, visited, i, component);
                res.add(component);
            }
        }

        return res;
    }
}
