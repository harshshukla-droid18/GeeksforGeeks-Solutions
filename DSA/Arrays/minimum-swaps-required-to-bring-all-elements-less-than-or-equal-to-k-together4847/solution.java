class Solution {
    int minSwap(int[] arr, int k) {

        int count = 0;

        // Count elements <= k
        for (int num : arr) {
            if (num <= k) {
                count++;
            }
        }

        // No swapping needed
        if (count <= 1) {
            return 0;
        }

        int bad = 0;

        // Count elements > k in first window
        for (int i = 0; i < count; i++) {
            if (arr[i] > k) {
                bad++;
            }
        }

        int minSwaps = bad;

        // Sliding window
        for (int i = count; i < arr.length; i++) {

            if (arr[i - count] > k) {
                bad--;
            }

            if (arr[i] > k) {
                bad++;
            }

            minSwaps = Math.min(minSwaps, bad);
        }

        return minSwaps;
    }
}