
import java.util.*;

class Solution {
    public ArrayList<Integer> sumClosest(int[] arr, int target) {
        ArrayList<Integer> ans = new ArrayList<>();

        if (arr.length < 2) {
            return ans;
        }

        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;

        long minDiff = Long.MAX_VALUE;
        int maxDistance = -1;

        while (left < right) {
            long sum = (long) arr[left] + arr[right];
            long diff = Math.abs(sum - target);
            int distance = arr[right] - arr[left];

            if (diff < minDiff ||
                (diff == minDiff && distance > maxDistance)) {

                minDiff = diff;
                maxDistance = distance;

                ans.clear();
                ans.add(arr[left]);
                ans.add(arr[right]);
            }

            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return ans;
    }
}
