
import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        HashMap<Integer, Integer> position = new HashMap<>();

        for (int i = 0; i < n; i++) {
            position.put(arr[i], i);
        }

        int[] p = new int[n];

        for (int i = 0; i < n; i++) {
            p[i] = position.get(sorted[i]);
        }

        int[] prev = new int[n];
        int[] next = new int[n];
        int[] stack = new int[n];

        int top = 0;

        // Previous smaller element
        for (int i = 0; i < n; i++) {
            while (top > 0 && p[stack[top - 1]] > p[i]) {
                top--;
            }

            prev[i] = (top == 0) ? -1 : stack[top - 1];
            stack[top++] = i;
        }

        top = 0;

        // Next smaller element
        for (int i = n - 1; i >= 0; i--) {
            while (top > 0 && p[stack[top - 1]] > p[i]) {
                top--;
            }

            next[i] = (top == 0) ? n : stack[top - 1];
            stack[top++] = i;
        }

        int[] bucket = new int[n];
        Arrays.fill(bucket, n);

        for (int i = 0; i < n; i++) {
            if (prev[i] != -1 && next[i] != n) {
                bucket[prev[i]] = Math.min(
                    bucket[prev[i]], next[i]
                );
            }
        }

        int[] firstBad = new int[n];
        int min = n;

        for (int i = n - 1; i >= 0; i--) {
            min = Math.min(min, bucket[i]);
            firstBad[i] = min;
        }

        int answer = 0;
        int left = 0;

        while (left < n) {
            answer++;
            left = firstBad[left];

            if (left == n) {
                break;
            }
        }

        return answer;
    }
}
