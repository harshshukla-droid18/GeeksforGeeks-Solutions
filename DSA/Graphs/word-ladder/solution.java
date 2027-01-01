import java.util.*;

class Solution {
    public int wordLadder(String[] words, String s, String e) {

        HashSet<String> set = new HashSet<>(Arrays.asList(words));

        if (!set.contains(e)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(s);

        set.remove(s);

        int length = 1;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                String word = queue.poll();

                if (word.equals(e)) {
                    return length;
                }

                char[] arr = word.toCharArray();

                for (int j = 0; j < arr.length; j++) {

                    char original = arr[j];

                    for (char ch = 'a'; ch <= 'z'; ch++) {

                        if (ch == original) {
                            continue;
                        }

                        arr[j] = ch;
                        String next = new String(arr);

                        if (set.contains(next)) {

                            if (next.equals(e)) {
                                return length + 1;
                            }

                            queue.offer(next);
                            set.remove(next);
                        }
                    }

                    arr[j] = original;
                }
            }

            length++;
        }

        return 0;
    }
}