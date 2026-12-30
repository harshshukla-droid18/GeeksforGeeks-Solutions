
import java.util.*;

class Solution {
    public Node mergeKLists(Node[] arr) {
        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.data, b.data)
        );

        for (Node node : arr) {
            if (node != null) {
                pq.offer(node);
            }
        }

        Node dummy = new Node(0);
        Node tail = dummy;

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            tail.next = current;
            tail = current;

            if (current.next != null) {
                pq.offer(current.next);
            }
        }

        tail.next = null;

        return dummy.next;
    }
}
