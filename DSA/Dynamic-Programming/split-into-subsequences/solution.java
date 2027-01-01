
import java.util.*;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        int n = arr.size();
        int[] tails = new int[n];
        int length = 0;

        for (int num : arr) {
            int left = 0;
            int right = length;

            // Find first element greater than num
            while (left < right) {
                int mid = left + (right - left) / 2;

                if (tails[mid] <= num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            tails[left] = num;

            if (left == length) {
                length++;
            }
        }

        return length;
    }
}
