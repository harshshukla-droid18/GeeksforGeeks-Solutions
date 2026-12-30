
class Solution {
    int maxProfit(int prices[], int k) {
        int n = prices.length;

        if (n < 2 || k == 0) {
            return 0;
        }

        int[] prev = new int[n];

        for (int t = 1; t <= k; t++) {
            int[] curr = new int[n];

            int maxDiff = -prices[0];

            for (int i = 1; i < n; i++) {
                curr[i] = Math.max(
                    curr[i - 1],
                    prices[i] + maxDiff
                );

                maxDiff = Math.max(
                    maxDiff,
                    prev[i] - prices[i]
                );
            }

            prev = curr;
        }

        return prev[n - 1];
    }
}
