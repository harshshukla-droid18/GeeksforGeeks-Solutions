
import java.util.*;

class Solution {
    public boolean wordBreak(String s, String[] dictionary) {
        HashSet<String> set = new HashSet<>();

        int maxLen = 0;

        for (String word : dictionary) {
            set.add(word);
            maxLen = Math.max(maxLen, word.length());
        }

        int n = s.length();
        boolean[] dp = new boolean[n + 1];

        dp[0] = true;

        for (int i = 1; i <= n; i++) {
            for (int len = 1; len <= maxLen && len <= i; len++) {

                if (dp[i - len] &&
                    set.contains(s.substring(i - len, i))) {

                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }
}
