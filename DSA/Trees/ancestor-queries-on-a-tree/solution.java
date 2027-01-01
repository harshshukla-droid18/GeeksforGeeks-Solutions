
import java.util.*;

class Solution {
    public ArrayList<Integer> kthAncestorQueries(int[] arr, int[][] queries) {

        int n = arr.length;
        int LOG = 1;

        while ((1 << LOG) <= n) {
            LOG++;
        }

        int[][] up = new int[LOG][n];

        // 1st ancestor of every node
        for (int i = 0; i < n; i++) {
            up[0][i] = arr[i];
        }

        // Build binary lifting table
        for (int j = 1; j < LOG; j++) {
            for (int i = 0; i < n; i++) {

                int parent = up[j - 1][i];

                if (parent == -1) {
                    up[j][i] = -1;
                } else {
                    up[j][i] = up[j - 1][parent];
                }
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Process queries
        for (int[] query : queries) {

            int node = query[0];
            int k = query[1];

            for (int j = 0; j < LOG && node != -1; j++) {

                if ((k & (1 << j)) != 0) {
                    node = up[j][node];
                }
            }

            result.add(node);
        }

        return result;
    }
}
