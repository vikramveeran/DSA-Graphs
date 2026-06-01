package Graphs;
import java.util.*;

class Solution {
    // Function to count connected components in an undirected graph
    public int countComponents(int V, int[][] edges) {       
        // Create adjacency list from edge list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        // Array to keep track of visited nodes
        boolean[] visited = new boolean[V];
        int components = 0;
        // Traverse all nodes in the graph
        for (int i = 0; i < V; i++) {       
           if (!visited[i]) {
                components++;
                // Start BFS from this node
                Queue<Integer> q = new LinkedList<>();
                q.offer(i);
                visited[i] = true;          
                while (!q.isEmpty()) {
                    int node = q.poll();

                    // Visit all unvisited neighbors
                    for (int nbr : adj.get(node)) {
                        if (!visited[nbr]) {
                            visited[nbr] = true;
                            q.offer(nbr);
                        }
                    }
                }
            }
        }
        return components;
    }
}
public class countComponents {
    public static void main(String[] args) {
        int V = 5;      
        int[][] edges = {{0, 1}, {1, 2}, {3, 4}};
        Solution sol = new Solution(); 
        System.out.println("Number of Connected Components: " + sol.countComponents(V, edges));
    }
}
