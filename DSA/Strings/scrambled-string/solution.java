
class Solution {

    int[][][] dp;
    int[][] prefix1;
    int[][] prefix2;

    public boolean isScramble(String s1, String s2) {

        int n = s1.length();

        if (n != s2.length()) {
            return false;
        }

        if (s1.equals(s2)) {
            return true;
        }

        dp = new int[n][n][n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k <= n; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }

        prefix1 = new int[n + 1][26];
        prefix2 = new int[n + 1][26];

        for (int i = 0; i < n; i++) {

            System.arraycopy(prefix1[i], 0,
                             prefix1[i + 1], 0, 26);

            System.arraycopy(prefix2[i], 0,
                             prefix2[i + 1], 0, 26);

            prefix1[i + 1][s1.charAt(i) - 'a']++;
            prefix2[i + 1][s2.charAt(i) - 'a']++;
        }

        return solve(s1, s2, 0, 0, n);
    }

    private boolean solve(
        String s1, String s2,
        int i, int j, int len
    ) {

        if (dp[i][j][len] != -1) {
            return dp[i][j][len] == 1;
        }

        if (s1.regionMatches(i, s2, j, len)) {
            dp[i][j][len] = 1;
            return true;
        }

        // Check character frequencies
        for (int c = 0; c < 26; c++) {

            int count1 = prefix1[i + len][c]
                       - prefix1[i][c];

            int count2 = prefix2[j + len][c]
                       - prefix2[j][c];

            if (count1 != count2) {
                dp[i][j][len] = 0;
                return false;
            }
        }

        // Try every possible split
        for (int k = 1; k < len; k++) {

            // Without swapping
            if (solve(s1, s2, i, j, k) &&
                solve(s1, s2, i + k, j + k, len - k)) {

                dp[i][j][len] = 1;
                return true;
            }

            // With swapping
            if (solve(s1, s2, i, j + len - k, k) &&
                solve(s1, s2, i + k, j, len - k)) {

                dp[i][j][len] = 1;
                return true;
            }
        }

        dp[i][j][len] = 0;
        return false;
    }
}
