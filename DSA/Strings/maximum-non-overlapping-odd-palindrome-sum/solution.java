class Solution {

    private int[] getPrefixMax(String s) {
        int n = s.length();
        int[] d = new int[n];
        int l = 0, r = -1;

        // Manacher's algorithm for odd-length palindromes
        for (int i = 0; i < n; i++) {
            int k = (i > r) ? 1 : Math.min(d[l + r - i], r - i + 1);

            while (i - k >= 0 && i + k < n &&
                   s.charAt(i - k) == s.charAt(i + k)) {
                k++;
            }

            d[i] = k;

            if (i + k - 1 > r) {
                l = i - k + 1;
                r = i + k - 1;
            }
        }

        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            right[i] = i + d[i] - 1;
        }

        int[] prefix = new int[n];
        int[] queue = new int[n];
        int head = 0, tail = 0;

        for (int i = 0; i < n; i++) {
            queue[tail++] = i;

            while (head < tail && right[queue[head]] < i) {
                head++;
            }

            int length = 2 * (i - queue[head]) + 1;

            prefix[i] = length;
            if (i > 0) {
                prefix[i] = Math.max(prefix[i], prefix[i - 1]);
            }
        }

        return prefix;
    }

    public int maxSum(String s) {
        int n = s.length();

        int[] prefix = getPrefixMax(s);

        String rev = new StringBuilder(s).reverse().toString();
        int[] reversePrefix = getPrefixMax(rev);

        int ans = 0;

        for (int i = 0; i < n - 1; i++) {
            int left = prefix[i];
            int right = reversePrefix[n - 2 - i];

            ans = Math.max(ans, left + right);
        }

        return ans;
    }
}