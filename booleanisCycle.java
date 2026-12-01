
import java.util.*;

class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (bfs(i, adj, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean bfs(int start,
                        ArrayList<ArrayList<Integer>> adj,
                        boolean[] visited) {

        Queue<int[]> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(new int[]{start, -1});

        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            int node = current[0];
            int parent = current[1];

            for (int neighbor : adj.get(node)) {

                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(new int[]{neighbor, node});
                }
                else if (neighbor != parent) {
                    return true;
                }
            }
        }

        return false;
    }
}
