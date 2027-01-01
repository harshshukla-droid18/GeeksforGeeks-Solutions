class Solution {
    public int getLongestPrefix(String s) {
        int n = s.length();
        int[] lps = new int[n];

        int len = 0;
        int i = 1;

        // Build LPS array
        while (i < n) {
            if (s.charAt(i) == s.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        // Find the smallest non-zero border
        int border = lps[n - 1];

        if (border == 0) {
            return -1;
        }

        while (lps[border - 1] != 0) {
            border = lps[border - 1];
        }

        return n - border;
    }
}