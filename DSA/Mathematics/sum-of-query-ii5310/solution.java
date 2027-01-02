import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> querySum(int[] arr, int[][] queries) {
        ArrayList<Integer> result = new ArrayList<>();

        int n = arr.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        for (int[] query : queries) {
            int l = query[0];
            int r = query[1];

            long sum = prefix[r] - prefix[l - 1];
            result.add((int) sum);
        }

        return result;
    }
}