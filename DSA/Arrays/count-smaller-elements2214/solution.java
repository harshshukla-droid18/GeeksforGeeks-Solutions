class Solution {
    public int[] lowerArray(int[] arr) {
        int n = arr.length;

        int[] ans = new int[n];
        int[] indices = new int[n];
        int[] temp = new int[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        mergeSort(arr, indices, temp, ans, 0, n - 1);

        return ans;
    }

    private void mergeSort(int[] arr, int[] indices, int[] temp,
                           int[] ans, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(arr, indices, temp, ans, left, mid);
        mergeSort(arr, indices, temp, ans, mid + 1, right);

        merge(arr, indices, temp, ans, left, mid, right);
    }

    private void merge(int[] arr, int[] indices, int[] temp,
                       int[] ans, int left, int mid, int right) {

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (arr[indices[j]] < arr[indices[i]]) {
                temp[k++] = indices[j++];
            } else {
                ans[indices[i]] += j - (mid + 1);
                temp[k++] = indices[i++];
            }
        }

        while (i <= mid) {
            ans[indices[i]] += j - (mid + 1);
            temp[k++] = indices[i++];
        }

        while (j <= right) {
            temp[k++] = indices[j++];
        }

        for (int p = left; p <= right; p++) {
            indices[p] = temp[p];
        }
    }
}