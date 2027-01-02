import java.util.HashMap;

class Solution {
    public int subCount(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        long prefixSum = 0;
        int count = 0;

        for (int num : arr) {
            prefixSum += num;

            int remainder = (int)(prefixSum % k);

            if (remainder < 0) {
                remainder += k;
            }

            count += map.getOrDefault(remainder, 0);

            map.put(remainder, map.getOrDefault(remainder, 0) + 1);
        }

        return count;
    }
}