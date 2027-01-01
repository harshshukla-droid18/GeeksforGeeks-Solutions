class Solution {

    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        boolean[] visited = new boolean[n];
        int[] visitRun = new int[n];
        int[] depth = new int[n];

        int longest = -1;
        int run = 0;

        for (int start = 0; start < n; start++) {

            if (visited[start]) {
                continue;
            }

            run++;

            int node = start;
            int steps = 0;

            while (node != -1 && !visited[node]) {

                visited[node] = true;
                visitRun[node] = run;
                depth[node] = steps++;

                if (adj.get(node).isEmpty()) {
                    node = -1;
                } else {
                    node = adj.get(node).get(0);
                }
            }

            // Check whether a cycle exists in this traversal
            if (node != -1 && visitRun[node] == run) {

                int cycleLength = steps - depth[node];

                longest = Math.max(longest, cycleLength);
            }
        }

        return longest;
    }
}