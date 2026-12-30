
import java.util.*;

class Solution {
    public int longestStringChain(String words[]) {
        Arrays.sort(words, (a, b) -> a.length() - b.length());

        HashMap<String, Integer> dp = new HashMap<>();

        int maxLength = 1;

        for (String word : words) {
            int currentLength = 1;

            // Remove one character at a time
            for (int i = 0; i < word.length(); i++) {
                String prev = word.substring(0, i)
                            + word.substring(i + 1);

                if (dp.containsKey(prev)) {
                    currentLength = Math.max(
                        currentLength,
                        dp.get(prev) + 1
                    );
                }
            }

            dp.put(word, Math.max(
                dp.getOrDefault(word, 0), currentLength
            ));

            maxLength = Math.max(maxLength, dp.get(word));
        }

        return maxLength;
    }
}
