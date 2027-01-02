class Solution {
    public int[] findSplit(int[] arr) {
        int n = arr.length;
        long total = 0;

        for (int num : arr) {
            total += num;
        }

        if (total % 3 != 0) {
            return new int[]{-1, -1};
        }

        long target = total / 3;
        long sum = 0;

        int first = -1;

        for (int i = 0; i < n - 2; i++) {
            sum += arr[i];

            if (sum == target) {
                first = i;
                break;
            }
        }

        if (first == -1) {
            return new int[]{-1, -1};
        }

        sum = 0;

        for (int i = first + 1; i < n - 1; i++) {
            sum += arr[i];

            if (sum == target) {
                return new int[]{first, i};
            }
        }

        return new int[]{-1, -1};
    }
}