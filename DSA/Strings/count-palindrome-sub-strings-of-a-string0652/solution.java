
class Solution {
    public int countPS(String s) {
        int n = s.length();
        int count = 0;

        for (int i = 0; i < n; i++) {

            // Odd length palindromes
            int left = i;
            int right = i;

            while (left >= 0 && right < n &&
                   s.charAt(left) == s.charAt(right)) {

                if (right - left + 1 >= 2) {
                    count++;
                }

                left--;
                right++;
            }

            // Even length palindromes
            left = i;
            right = i + 1;

            while (left >= 0 && right < n &&
                   s.charAt(left) == s.charAt(right)) {

                count++;

                left--;
                right++;
            }
        }

        return count;
    }
}
