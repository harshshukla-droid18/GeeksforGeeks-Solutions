
class Solution {

    Node reverseBetween(int a, int b, Node head) {

        if (head == null || a == b) {
            return head;
        }

        Node prev = null;
        Node curr = head;

        // Reach position a
        for (int i = 1; i < a; i++) {
            prev = curr;
            curr = curr.next;
        }

        Node beforeSublist = prev;
        Node sublistTail = curr;

        Node next = null;
        Node reversed = null;

        // Reverse nodes from position a to b
        for (int i = a; i <= b; i++) {
            next = curr.next;
            curr.next = reversed;
            reversed = curr;
            curr = next;
        }

        // Connect the reversed sublist
        if (beforeSublist != null) {
            beforeSublist.next = reversed;
        } else {
            head = reversed;
        }

        sublistTail.next = curr;

        return head;
    }
}
