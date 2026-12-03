
import java.util.*;

class Solution {

    boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {

        int n = adj.size();
        int[] color = new int[n];

        return solve(0, color, adj, m, n);
    }

    boolean solve(int node, int[] color,
                  ArrayList<ArrayList<Integer>> adj,
                  int m, int n) {

        if (node == n) {
            return true;
        }

        for (int c = 1; c <= m; c++) {

            if (isSafe(node, c, color, adj)) {

                color[node] = c;

                if (solve(node + 1, color, adj, m, n)) {
                    return true;
                }

                color[node] = 0;
            }
        }

        return false;
    }

    boolean isSafe(int node, int c, int[] color,
                   ArrayList<ArrayList<Integer>> adj) {

        for (int neighbor : adj.get(node)) {

            if (color[neighbor] == c) {
                return false;
            }
        }

        return true;
    }
}
