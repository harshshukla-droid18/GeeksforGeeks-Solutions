class Solution {
    public int countPairs(java.util.List<Integer> arr) {
        int n = arr.size();

        long[] nums = new long[n];

        for (int i = 0; i < n; i++) {
            nums[i] = (long) i * arr.get(i);
        }

        long[] temp = new long[n];

        return (int) mergeSort(nums, temp, 0, n - 1);
    }

    private long mergeSort(long[] arr, long[] temp, int left, int right) {
        if (left >= right) {
            return 0;
        }

        int mid = left + (right - left) / 2;

        long count = 0;

        count += mergeSort(arr, temp, left, mid);
        count += mergeSort(arr, temp, mid + 1, right);
        count += merge(arr, temp, left, mid, right);

        return count;
    }

    private long merge(long[] arr, long[] temp,
                       int left, int mid, int right) {

        int i = left;
        int j = mid + 1;
        int k = left;

        long count = 0;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                count += mid - i + 1;
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        for (int x = left; x <= right; x++) {
            arr[x] = temp[x];
        }

        return count;
    }
}