
import java.util.*;

class Solution {
    public int countAllPaths(Node root, int k) {
        HashMap<Long, Integer> map = new HashMap<>();

        map.put(0L, 1);

        return dfs(root, 0L, k, map);
    }

    private int dfs(Node root, long sum, long k,
                    HashMap<Long, Integer> map) {

        if (root == null) {
            return 0;
        }

        sum += root.data;

        int count = map.getOrDefault(sum - k, 0);

        map.put(sum, map.getOrDefault(sum, 0) + 1);

        count += dfs(root.left, sum, k, map);
        count += dfs(root.right, sum, k, map);

        map.put(sum, map.get(sum) - 1);

        return count;
    }
}
