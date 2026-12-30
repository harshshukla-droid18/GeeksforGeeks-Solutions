
class Solution {
    public Node rotate(Node head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        Node tail = head;
        int length = 1;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k = k % length;

        if (k == 0) {
            return head;
        }

        Node current = head;

        for (int i = 1; i < k; i++) {
            current = current.next;
        }

        Node newHead = current.next;

        current.next = null;
        tail.next = head;

        return newHead;
    }
}
