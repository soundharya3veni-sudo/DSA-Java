
import java.util.*;

class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        int[] color = new int[n];
        Arrays.fill(color, -1);

        for (int i = 0; i < n; i++) {

            if (color[i] == -1) {

                Queue<Integer> queue = new LinkedList<>();

                queue.add(i);
                color[i] = 0;

                while (!queue.isEmpty()) {

                    int node = queue.poll();

                    for (int neighbor : adj.get(node)) {

                        if (color[neighbor] == -1) {

                            color[neighbor] = 1 - color[node];
                            queue.add(neighbor);

                        } else if (color[neighbor] == color[node]) {

                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}
