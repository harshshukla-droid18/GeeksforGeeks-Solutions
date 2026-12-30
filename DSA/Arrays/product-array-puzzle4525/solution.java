
class Solution {
    public static int[] productExceptSelf(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];

        int zeroCount = 0;
        long product = 1;

        for (int num : arr) {
            if (num == 0) {
                zeroCount++;
            } else {
                product *= num;
            }
        }

        if (zeroCount > 1) {
            return res;
        }

        for (int i = 0; i < n; i++) {
            if (zeroCount == 1) {
                res[i] = (arr[i] == 0) ? (int) product : 0;
            } else {
                res[i] = (int) (product / arr[i]);
            }
        }

        return res;
    }
}
