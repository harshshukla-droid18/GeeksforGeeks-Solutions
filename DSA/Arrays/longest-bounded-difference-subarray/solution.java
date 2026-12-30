
import java.util.*;

class Solution {
    public ArrayList<Integer> longestSubarray(int[] arr, int x) {
        ArrayList<Integer> result = new ArrayList<>();

        Deque<Integer> minDeque = new ArrayDeque<>();
        Deque<Integer> maxDeque = new ArrayDeque<>();

        int left = 0;
        int bestLeft = 0;
        int bestRight = -1;
        int maxLength = 0;

        for (int right = 0; right < arr.length; right++) {

            while (!minDeque.isEmpty() &&
                   arr[minDeque.peekLast()] > arr[right]) {
                minDeque.pollLast();
            }
            minDeque.offerLast(right);

            while (!maxDeque.isEmpty() &&
                   arr[maxDeque.peekLast()] < arr[right]) {
                maxDeque.pollLast();
            }
            maxDeque.offerLast(right);

            while ((long) arr[maxDeque.peekFirst()] -
                   arr[minDeque.peekFirst()] > x) {

                if (minDeque.peekFirst() == left) {
                    minDeque.pollFirst();
                }

                if (maxDeque.peekFirst() == left) {
                    maxDeque.pollFirst();
                }

                left++;
            }

            int currentLength = right - left + 1;

            // Strictly greater preserves the earliest starting index on ties.
            if (currentLength > maxLength) {
                maxLength = currentLength;
                bestLeft = left;
                bestRight = right;
            }
        }

        for (int i = bestLeft; i <= bestRight; i++) {
            result.add(arr[i]);
        }

        return result;
    }
}
