
class Solution {
    public int countTriplets(int[] arr, int target) {
        int n = arr.length;
        long count = 0;

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                long sum = (long) arr[i] + arr[left] + arr[right];

                if (sum == target) {
                    if (arr[left] == arr[right]) {
                        long m = right - left + 1;
                        count += m * (m - 1) / 2;
                        break;
                    }

                    int leftCount = 1;
                    int rightCount = 1;

                    while (left + 1 < right &&
                           arr[left] == arr[left + 1]) {
                        leftCount++;
                        left++;
                    }

                    while (right - 1 > left &&
                           arr[right] == arr[right - 1]) {
                        rightCount++;
                        right--;
                    }

                    count += (long) leftCount * rightCount;

                    left++;
                    right--;

                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return (int) count;
    }
}
