
class Solution {
    int maxSum;

    int findMaxSum(Node root) {
        maxSum = Integer.MIN_VALUE;

        maxPath(root);

        return maxSum;
    }

    private int maxPath(Node root) {
        if (root == null) {
            return 0;
        }

        int left = Math.max(0, maxPath(root.left));
        int right = Math.max(0, maxPath(root.right));

        int currentSum = root.data + left + right;

        maxSum = Math.max(maxSum, currentSum);

        return root.data + Math.max(left, right);
    }
}
