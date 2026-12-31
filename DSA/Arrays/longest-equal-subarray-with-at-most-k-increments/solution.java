class Solution {
    public int longestEqualK(int[] arr, int k) {
        int left = 0;
        int maxLength = 0;
        long sum = 0;

        java.util.ArrayDeque<Integer> deque = new java.util.ArrayDeque<>();

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            while (!deque.isEmpty() &&
                   arr[deque.peekLast()] <= arr[right]) {
                deque.pollLast();
            }

            deque.offerLast(right);

            while ((long) arr[deque.peekFirst()] * (right - left + 1) - sum > k) {
                if (deque.peekFirst() == left) {
                    deque.pollFirst();
                }

                sum -= arr[left];
                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}