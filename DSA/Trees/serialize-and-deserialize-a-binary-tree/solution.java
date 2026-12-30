
class Solution {

    public java.util.ArrayList<Integer> serialize(Node root) {

        java.util.ArrayList<Integer> result = new java.util.ArrayList<>();

        if (root == null) {
            return result;
        }

        java.util.Queue<Node> queue = new java.util.LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {

            Node curr = queue.poll();

            if (curr == null) {
                result.add(-1);
                continue;
            }

            result.add(curr.data);

            queue.add(curr.left);
            queue.add(curr.right);
        }

        return result;
    }

    public Node deSerialize(java.util.ArrayList<Integer> A) {

        if (A == null || A.isEmpty()) {
            return null;
        }

        Node root = new Node(A.get(0));

        java.util.Queue<Node> queue = new java.util.LinkedList<>();
        queue.add(root);

        int i = 1;

        while (!queue.isEmpty() && i < A.size()) {

            Node curr = queue.poll();

            // Left child
            int leftValue = A.get(i++);

            if (leftValue != -1) {
                curr.left = new Node(leftValue);
                queue.add(curr.left);
            }

            // Right child
            if (i < A.size()) {

                int rightValue = A.get(i++);

                if (rightValue != -1) {
                    curr.right = new Node(rightValue);
                    queue.add(curr.right);
                }
            }
        }

        return root;
    }
}
