class Solution {
    public boolean areRotations(String s1, String s2) {
        int n = s1.length();

        if (n != s2.length()) {
            return false;
        }

        if (n == 0) {
            return true;
        }

        int[] lps = new int[n];

        // Build LPS array
        int len = 0;
        int i = 1;

        while (i < n) {
            if (s2.charAt(i) == s2.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }

        // Search s2 in virtual s1 + s1
        i = 0;
        int j = 0;

        while (i < 2 * n - 1) {
            char ch = s1.charAt(i % n);

            if (ch == s2.charAt(j)) {
                i++;
                j++;

                if (j == n) {
                    return true;
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }

        return false;
    }
}