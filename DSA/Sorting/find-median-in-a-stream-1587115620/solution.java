
import java.util.*;

class Solution {
    public ArrayList<Double> getMedian(int[] arr) {
        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        PriorityQueue<Integer> minHeap =
            new PriorityQueue<>();

        ArrayList<Double> result = new ArrayList<>();

        for (int num : arr) {
            if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
                maxHeap.offer(num);
            } else {
                minHeap.offer(num);
            }

            if (maxHeap.size() > minHeap.size() + 1) {
                minHeap.offer(maxHeap.poll());
            } else if (minHeap.size() > maxHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }

            if (maxHeap.size() == minHeap.size()) {
                result.add((maxHeap.peek() + (double) minHeap.peek()) / 2);
            } else {
                result.add((double) maxHeap.peek());
            }
        }

        return result;
    }
}
