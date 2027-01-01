
class Solution {

    private Node reverse(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    private Node removeLeadingZeros(Node head) {
        while (head != null && head.data == 0 && head.next != null) {
            head = head.next;
        }
        return head;
    }

    private int compare(Node a, Node b) {
        int lenA = 0;
        int lenB = 0;

        Node temp = a;
        while (temp != null) {
            lenA++;
            temp = temp.next;
        }

        temp = b;
        while (temp != null) {
            lenB++;
            temp = temp.next;
        }

        if (lenA != lenB) {
            return Integer.compare(lenA, lenB);
        }

        while (a != null) {
            if (a.data != b.data) {
                return Integer.compare(a.data, b.data);
            }
            a = a.next;
            b = b.next;
        }

        return 0;
    }

    public Node subLinkedList(Node head1, Node head2) {

        head1 = removeLeadingZeros(head1);
        head2 = removeLeadingZeros(head2);

        int cmp = compare(head1, head2);

        if (cmp == 0) {
            return new Node(0);
        }

        Node larger = (cmp > 0) ? head1 : head2;
        Node smaller = (cmp > 0) ? head2 : head1;

        Node revA = reverse(larger);
        Node revB = reverse(smaller);

        Node a = revA;
        Node b = revB;

        Node result = null;
        int borrow = 0;

        while (a != null) {
            int diff = a.data - borrow;

            if (b != null) {
                diff -= b.data;
                b = b.next;
            }

            borrow = 0;

            if (diff < 0) {
                diff += 10;
                borrow = 1;
            }

            Node newNode = new Node(diff);
            newNode.next = result;
            result = newNode;

            a = a.next;
        }

        reverse(revA);
        reverse(revB);

        return removeLeadingZeros(result);
    }
}
