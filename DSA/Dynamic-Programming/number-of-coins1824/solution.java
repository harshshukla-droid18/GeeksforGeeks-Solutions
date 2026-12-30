
class Solution {
    public int minCoins(int coins[], int sum) {
        int[] dp = new int[sum + 1];

        int INF = sum + 1;
        java.util.Arrays.fill(dp, INF);

        dp[0] = 0;

        for (int coin : coins) {
            for (int j = coin; j <= sum; j++) {
                dp[j] = Math.min(dp[j], 1 + dp[j - coin]);
            }
        }

        return dp[sum] == INF ? -1 : dp[sum];
    }
}
