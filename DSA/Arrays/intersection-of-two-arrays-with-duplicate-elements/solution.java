import java.util.*;

class Solution {
    public ArrayList<Integer> intersect(int[] a, int[] b) {
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> result = new ArrayList<>();

        for (int num : b) {
            set.add(num);
        }

        for (int num : a) {
            if (set.contains(num)) {
                result.add(num);
                set.remove(num);
            }
        }

        return result;
    }
}