class Solution {
    public ArrayList<Integer> palQueries(String s, int[][] queries) {
        int n = s.length();

        int[] odd = new int[n];
        int[] even = new int[n];

        // Odd length palindromes
        int l = 0, r = -1;

        for (int i = 0; i < n; i++) {
            int k = (i > r) ? 1 :
                    Math.min(odd[l + r - i], r - i + 1);

            while (i - k >= 0 && i + k < n &&
                   s.charAt(i - k) == s.charAt(i + k)) {
                k++;
            }

            odd[i] = k;

            if (i + k - 1 > r) {
                l = i - k + 1;
                r = i + k - 1;
            }
        }

        // Even length palindromes
        l = 0;
        r = -1;

        for (int i = 0; i < n; i++) {
            int k = (i > r) ? 0 :
                    Math.min(even[l + r - i + 1], r - i + 1);

            while (i - k - 1 >= 0 && i + k < n &&
                   s.charAt(i - k - 1) == s.charAt(i + k)) {
                k++;
            }

            even[i] = k;

            if (i + k - 1 > r) {
                l = i - k;
                r = i + k - 1;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        // Process queries
        for (int[] query : queries) {
            int left = query[0];
            int right = query[1];

            int len = right - left + 1;
            int center = (left + right) / 2;

            boolean isPalindrome;

            if (len % 2 == 1) {
                isPalindrome = odd[center] >= (len + 1) / 2;
            } else {
                center = (left + right + 1) / 2;
                isPalindrome = even[center] >= len / 2;
            }

            ans.add(isPalindrome ? 1 : 0);
        }

        return ans;
    }
}