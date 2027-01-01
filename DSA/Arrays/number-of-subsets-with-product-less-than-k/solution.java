
import java.util.*;

class Solution {
    public int numOfSubsets(int[] arr, int k) {
        int n = arr.length;
        int mid = n / 2;

        ArrayList<Long> left = new ArrayList<>();
        ArrayList<Long> right = new ArrayList<>();

        generate(arr, 0, mid, 1L, k, left);
        generate(arr, mid, n, 1L, k, right);

        Collections.sort(right);

        long count = 0;

        for (long product : left) {
            long limit = k / product;

            int low = 0;
            int high = right.size();

            // Find first index where product is greater than limit
            while (low < high) {
                int m = low + (high - low) / 2;

                if (right.get(m) <= limit) {
                    low = m + 1;
                } else {
                    high = m;
                }
            }

            count += low;
        }

        // Exclude the empty subset
        return (int) (count - 1);
    }

    private void generate(int[] arr, int start, int end,
                          long product, int k,
                          ArrayList<Long> list) {

        if (start == end) {
            list.add(product);
            return;
        }

        // Do not select current element
        generate(arr, start + 1, end, product, k, list);

        // Select current element if product remains valid
        if (arr[start] <= k / product) {
            generate(arr, start + 1, end,
                     product * arr[start], k, list);
        }
    }
}
