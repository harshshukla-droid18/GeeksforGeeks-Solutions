
class Solution {

    int moves;

    public int distCandy(Node root) {
        moves = 0;
        distribute(root);
        return moves;
    }

    private int distribute(Node root) {
        if (root == null) {
            return 0;
        }

        int left = distribute(root.left);
        int right = distribute(root.right);

        moves += Math.abs(left) + Math.abs(right);

        return root.data + left + right - 1;
    }
}
