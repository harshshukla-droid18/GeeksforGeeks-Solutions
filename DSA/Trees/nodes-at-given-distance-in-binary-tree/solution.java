
class Solution {

    public java.util.ArrayList<Integer> kDistanceNodes(
        Node root, int target, int k) {

        java.util.ArrayList<Integer> result =
            new java.util.ArrayList<>();

        if (root == null) return result;

        java.util.HashMap<Node, Node> parent =
            new java.util.HashMap<>();

        java.util.Queue<Node> queue =
            new java.util.LinkedList<>();

        queue.add(root);

        Node targetNode = null;

        // Store parent of every node
        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            if (curr.data == target) {
                targetNode = curr;
            }

            if (curr.left != null) {
                parent.put(curr.left, curr);
                queue.add(curr.left);
            }

            if (curr.right != null) {
                parent.put(curr.right, curr);
                queue.add(curr.right);
            }
        }

        if (targetNode == null) return result;

        // BFS from target
        java.util.HashSet<Node> visited =
            new java.util.HashSet<>();

        queue.add(targetNode);
        visited.add(targetNode);

        int distance = 0;

        while (!queue.isEmpty() && distance < k) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {
                Node curr = queue.poll();

                if (curr.left != null &&
                    visited.add(curr.left)) {
                    queue.add(curr.left);
                }

                if (curr.right != null &&
                    visited.add(curr.right)) {
                    queue.add(curr.right);
                }

                Node p = parent.get(curr);

                if (p != null && visited.add(p)) {
                    queue.add(p);
                }
            }

            distance++;
        }

        while (!queue.isEmpty()) {
            result.add(queue.poll().data);
        }

        java.util.Collections.sort(result);

        return result;
    }
}
