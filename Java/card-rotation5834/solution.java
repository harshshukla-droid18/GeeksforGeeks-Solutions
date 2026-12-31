
import java.util.*;

class Solution {

    static class Node {
        int val, size;
        long priority;
        Node left, right;

        Node(int val, long priority) {
            this.val = val;
            this.priority = priority;
            this.size = 1;
        }
    }

    Node splitLeft, splitRight;

    int size(Node node) {
        return node == null ? 0 : node.size;
    }

    void update(Node node) {
        if (node != null) {
            node.size = 1 + size(node.left) + size(node.right);
        }
    }

    // Split into first k elements and remaining elements
    void split(Node root, int k) {
        if (root == null) {
            splitLeft = null;
            splitRight = null;
            return;
        }

        int leftSize = size(root.left);

        if (k <= leftSize) {
            split(root.left, k);

            Node leftPart = splitLeft;
            root.left = splitRight;

            update(root);

            splitLeft = leftPart;
            splitRight = root;
        } else {
            split(root.right, k - leftSize - 1);

            Node rightPart = splitRight;
            root.right = splitLeft;

            update(root);

            splitLeft = root;
            splitRight = rightPart;
        }
    }

    Node merge(Node a, Node b) {
        if (a == null) return b;
        if (b == null) return a;

        if (a.priority > b.priority) {
            a.right = merge(a.right, b);
            update(a);
            return a;
        } else {
            b.left = merge(a, b.left);
            update(b);
            return b;
        }
    }

    void inorder(Node root, ArrayList<Integer> result) {
        if (root == null) return;

        inorder(root.left, result);
        result.add(root.val);
        inorder(root.right, result);
    }

    public ArrayList<Integer> rotation(int n) {
        Node root = null;
        Random random = new Random();

        for (int k = n; k >= 1; k--) {
            int m = size(root) + 1;

            int rotations = k % m;
            int cut = m - 1 - rotations;

            split(root, cut);

            Node prefix = splitLeft;
            Node suffix = splitRight;

            Node current = new Node(k, random.nextLong());

            root = merge(
                merge(suffix, current),
                prefix
            );
        }

        ArrayList<Integer> result = new ArrayList<>(n);
        inorder(root, result);

        return result;
    }
}
