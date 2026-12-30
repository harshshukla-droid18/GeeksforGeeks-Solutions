
class Solution {
    public int countWays(String s) {
        int n = s.length();
        int mod = 1000000007;

        if (s.charAt(0) == '0') {
            return 0;
        }

        long prev2 = 1;
        long prev1 = 1;

        for (int i = 1; i < n; i++) {
            long curr = 0;

            // Single digit decoding
            if (s.charAt(i) != '0') {
                curr = prev1;
            }

            // Two digit decoding (10 to 26)
            int num = (s.charAt(i - 1) - '0') * 10
                    + (s.charAt(i) - '0');

            if (num >= 10 && num <= 26) {
                curr = (curr + prev2) % mod;
            }

            prev2 = prev1;
            prev1 = curr;
        }

        return (int) (prev1 % mod);
    }
}
