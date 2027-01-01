
class Solution {

    public int findDist(Node root, int a, int b) {

        if (a == b) {
            return 0;
        }

        Node lca = findLCA(root, a, b);

        int distA = findDepth(lca, a, 0);
        int distB = findDepth(lca, b, 0);

        return distA + distB;
    }

    private Node findLCA(Node root, int a, int b) {

        if (root == null) {
            return null;
        }

        if (root.data == a || root.data == b) {
            return root;
        }

        Node left = findLCA(root.left, a, b);
        Node right = findLCA(root.right, a, b);

        if (left != null && right != null) {
            return root;
        }

        return (left != null) ? left : right;
    }

    private int findDepth(Node root, int target, int depth) {

        if (root == null) {
            return -1;
        }

        if (root.data == target) {
            return depth;
        }

        int left = findDepth(root.left, target, depth + 1);

        if (left != -1) {
            return left;
        }

        return findDepth(root.right, target, depth + 1);
    }
}
