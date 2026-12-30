
class Solution {
    static final int MOD = 1000000007;

    public int countWays(String s) {
        int m = (s.length() + 1) / 2;

        long[][] trueDP = new long[m][m];
        long[][] falseDP = new long[m][m];

        // Base cases
        for (int i = 0; i < m; i++) {
            if (s.charAt(2 * i) == 'T') {
                trueDP[i][i] = 1;
            } else {
                falseDP[i][i] = 1;
            }
        }

        // Partition DP
        for (int len = 2; len <= m; len++) {
            for (int i = 0; i <= m - len; i++) {
                int j = i + len - 1;

                for (int k = i; k < j; k++) {
                    long LT = trueDP[i][k];
                    long LF = falseDP[i][k];
                    long RT = trueDP[k + 1][j];
                    long RF = falseDP[k + 1][j];

                    char op = s.charAt(2 * k + 1);

                    if (op == '&') {
                        trueDP[i][j] =
                            (trueDP[i][j] + LT * RT) % MOD;

                        falseDP[i][j] =
                            (falseDP[i][j] +
                            LT * RF + LF * RT + LF * RF) % MOD;
                    }
                    else if (op == '|') {
                        trueDP[i][j] =
                            (trueDP[i][j] +
                            LT * RT + LT * RF + LF * RT) % MOD;

                        falseDP[i][j] =
                            (falseDP[i][j] + LF * RF) % MOD;
                    }
                    else if (op == '^') {
                        trueDP[i][j] =
                            (trueDP[i][j] +
                            LT * RF + LF * RT) % MOD;

                        falseDP[i][j] =
                            (falseDP[i][j] +
                            LT * RT + LF * RF) % MOD;
                    }
                }
            }
        }

        return (int) trueDP[0][m - 1];
    }
}
