
import java.util.*;

class Solution {

    void dfs1(int node, ArrayList<ArrayList<Integer>> adj,
              boolean[] visited, Stack<Integer> st) {

        visited[node] = true;

        for (int nei : adj.get(node)) {
            if (!visited[nei]) {
                dfs1(nei, adj, visited, st);
            }
        }

        st.push(node);
    }

    void dfs2(int node, ArrayList<ArrayList<Integer>> rev,
              boolean[] visited) {

        visited[node] = true;

        for (int nei : rev.get(node)) {
            if (!visited[nei]) {
                dfs2(nei, rev, visited);
            }
        }
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];
        Stack<Integer> st = new Stack<>();

        // First DFS
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, st);
            }
        }

        // Reverse graph
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            rev.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            for (int nei : adj.get(i)) {
                rev.get(nei).add(i);
            }
        }

        // Second DFS
        Arrays.fill(visited, false);

        int count = 0;

        while (!st.isEmpty()) {
            int node = st.pop();

            if (!visited[node]) {
                dfs2(node, rev, visited);
                count++;
            }
        }

        return count;
    }
}
