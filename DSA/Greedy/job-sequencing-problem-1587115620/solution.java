
import java.util.*;

class Solution {
    public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
        int n = deadline.length;

        int maxDeadline = 0;

        for (int d : deadline) {
            maxDeadline = Math.max(maxDeadline, d);
        }

        Integer[] jobs = new Integer[n];

        for (int i = 0; i < n; i++) {
            jobs[i] = i;
        }

        Arrays.sort(jobs, (a, b) ->
            Integer.compare(profit[b], profit[a])
        );

        int[] parent = new int[maxDeadline + 1];

        for (int i = 0; i <= maxDeadline; i++) {
            parent[i] = i;
        }

        int count = 0;
        int maxProfit = 0;

        for (int index : jobs) {
            int slot = find(parent, Math.min(deadline[index], maxDeadline));

            if (slot > 0) {
                count++;
                maxProfit += profit[index];

                parent[slot] = find(parent, slot - 1);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        result.add(count);
        result.add(maxProfit);

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }
}
