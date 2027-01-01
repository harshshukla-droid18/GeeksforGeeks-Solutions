import java.util.*;

class Solution {

    private int timer;
    private int[] disc;
    private int[] low;
    private boolean[] visited;

    public ArrayList<ArrayList<Integer>> findBridges(
            ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        disc = new int[n];
        low = new int[n];
        visited = new boolean[n];
        timer = 0;

        ArrayList<ArrayList<Integer>> bridges = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, -1, adj, bridges);
            }
        }

        return bridges;
    }

    private void dfs(int node, int parent,
                     ArrayList<ArrayList<Integer>> adj,
                     ArrayList<ArrayList<Integer>> bridges) {

        visited[node] = true;
        disc[node] = low[node] = ++timer;

        for (int neighbor : adj.get(node)) {

            if (neighbor == parent) {
                continue;
            }

            if (!visited[neighbor]) {

                dfs(neighbor, node, adj, bridges);

                low[node] = Math.min(low[node], low[neighbor]);

                // Bridge condition
                if (low[neighbor] > disc[node]) {

                    ArrayList<Integer> edge = new ArrayList<>();
                    edge.add(Math.min(node, neighbor));
                    edge.add(Math.max(node, neighbor));

                    bridges.add(edge);
                }

            } else {

                low[node] = Math.min(low[node], disc[neighbor]);
            }
        }
    }
}