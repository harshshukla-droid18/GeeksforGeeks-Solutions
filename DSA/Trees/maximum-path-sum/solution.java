
class Solution {

    int maxPathSum(Node root) {
        if (root == null) {
            return -1;
        }

        int[] maxSum = {Integer.MIN_VALUE};

        findMaxPath(root, maxSum);

        return maxSum[0] == Integer.MIN_VALUE ? -1 : maxSum[0];
    }

    int findMaxPath(Node root, int[] maxSum) {

        if (root == null) {
            return 0;
        }

        // Leaf node
        if (root.left == null && root.right == null) {
            return root.data;
        }

        // Only right subtree exists
        if (root.left == null) {
            return root.data + findMaxPath(root.right, maxSum);
        }

        // Only left subtree exists
        if (root.right == null) {
            return root.data + findMaxPath(root.left, maxSum);
        }

        // Both subtrees exist
        int leftSum = findMaxPath(root.left, maxSum);
        int rightSum = findMaxPath(root.right, maxSum);

        // Update maximum path between two leaves
        maxSum[0] = Math.max(maxSum[0],
                             leftSum + root.data + rightSum);

        // Return maximum root-to-leaf path
        return root.data + Math.max(leftSum, rightSum);
    }
}
