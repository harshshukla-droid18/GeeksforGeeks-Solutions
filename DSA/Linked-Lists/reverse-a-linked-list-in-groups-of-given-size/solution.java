class Solution {
    public Node reverseKGroup(Node head, int k) {
        Node curr = head;
        Node prev = null;

        while (curr != null) {
            Node groupPrev = prev;
            Node groupTail = curr;
            Node next = null;

            int count = 0;

            while (curr != null && count < k) {
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
                count++;
            }

            if (groupPrev == null) {
                head = prev;
            } else {
                groupPrev.next = prev;
            }

            groupTail.next = curr;
            prev = groupTail;
        }

        return head;
    }
}