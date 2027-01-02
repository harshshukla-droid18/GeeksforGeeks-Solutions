import java.util.ArrayList;
import java.util.Arrays;

class Solution {
    public ArrayList<Integer> asciirange(String s) {
        ArrayList<Integer> result = new ArrayList<>();

        int[] first = new int[256];
        int[] last = new int[256];

        Arrays.fill(first, -1);

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (first[ch] == -1) {
                first[ch] = i;
            }

            last[ch] = i;
        }

        int[] prefix = new int[s.length() + 1];

        for (int i = 0; i < s.length(); i++) {
            prefix[i + 1] = prefix[i] + s.charAt(i);
        }

        for (int ch = 0; ch < 256; ch++) {
            if (first[ch] != -1 && last[ch] > first[ch]) {
                int sum = prefix[last[ch]] - prefix[first[ch] + 1];

                if (sum != 0) {
                    result.add(sum);
                }
            }
        }

        return result;
    }
}