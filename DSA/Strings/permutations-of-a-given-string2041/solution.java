
import java.util.*;

class Solution {
    public ArrayList<String> findPermutation(String s) {
        ArrayList<String> result = new ArrayList<>();

        char[] arr = s.toCharArray();
        Arrays.sort(arr);

        boolean[] used = new boolean[arr.length];

        backtrack(arr, used, new StringBuilder(), result);

        return result;
    }

    private void backtrack(char[] arr, boolean[] used,
                           StringBuilder current,
                           ArrayList<String> result) {

        if (current.length() == arr.length) {
            result.add(current.toString());
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            if (used[i]) {
                continue;
            }

            if (i > 0 && arr[i] == arr[i - 1] && !used[i - 1]) {
                continue;
            }

            used[i] = true;
            current.append(arr[i]);

            backtrack(arr, used, current, result);

            current.deleteCharAt(current.length() - 1);
            used[i] = false;
        }
    }
}
