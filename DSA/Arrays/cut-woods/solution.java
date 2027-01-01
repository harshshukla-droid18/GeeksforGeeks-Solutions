class Solution {
    int maxHeight(int[] arr, int m) {
        int low = 0;
        int high = 0;

        for (int height : arr) {
            high = Math.max(high, height);
        }

        int ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            long wood = 0;

            for (int height : arr) {
                if (height > mid) {
                    wood += height - mid;
                }
            }

            if (wood >= m) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }
}