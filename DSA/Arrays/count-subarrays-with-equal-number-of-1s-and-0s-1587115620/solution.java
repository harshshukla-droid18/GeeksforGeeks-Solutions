import java.util.HashMap;

class Solution {
    public int countSubarray(int arr[]) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int count = 0;

        map.put(0, 1);

        for (int num : arr) {
            if (num == 1) {
                sum++;
            } else {
                sum--;
            }

            count += map.getOrDefault(sum, 0);

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}