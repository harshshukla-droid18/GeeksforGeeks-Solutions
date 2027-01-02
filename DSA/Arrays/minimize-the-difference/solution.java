class Solution {
    public int minDiff(int k, int[] arr) {
        int n = arr.length;

        int[] suffixMin = new int[n + 1];
        int[] suffixMax = new int[n + 1];

        suffixMin[n] = Integer.MAX_VALUE;
        suffixMax[n] = Integer.MIN_VALUE;

        // Suffix minimum and maximum
        for (int i = n - 1; i >= 0; i--) {
            suffixMin[i] = Math.min(arr[i], suffixMin[i + 1]);
            suffixMax[i] = Math.max(arr[i], suffixMax[i + 1]);
        }

        int prefixMin = Integer.MAX_VALUE;
        int prefixMax = Integer.MIN_VALUE;

        int ans = Integer.MAX_VALUE;

        // Try every possible subarray removal
        for (int i = 0; i <= n - k; i++) {
            int minVal = Math.min(prefixMin, suffixMin[i + k]);
            int maxVal = Math.max(prefixMax, suffixMax[i + k]);

            ans = Math.min(ans, maxVal - minVal);

            if (i < n - k) {
                prefixMin = Math.min(prefixMin, arr[i]);
                prefixMax = Math.max(prefixMax, arr[i]);
            }
        }

        return ans;
    }
}