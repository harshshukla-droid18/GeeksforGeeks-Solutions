class Solution {
    public int longestSubarray(int[] arr, int k) {
        int n = arr.length;

        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (arr[i] > k) {
                prefix[i + 1] = prefix[i] + 1;
            } else {
                prefix[i + 1] = prefix[i] - 1;
            }
        }

        int[] stack = new int[n + 1];
        int top = -1;

        // Store indices of decreasing prefix sums
        for (int i = 0; i <= n; i++) {
            if (top == -1 || prefix[i] < prefix[stack[top]]) {
                stack[++top] = i;
            }
        }

        int maxLen = 0;

        // Find the longest positive-sum subarray
        for (int j = n; j >= 0; j--) {
            while (top >= 0 && prefix[stack[top]] < prefix[j]) {
                maxLen = Math.max(maxLen, j - stack[top]);
                top--;
            }
        }

        return maxLen;
    }
}