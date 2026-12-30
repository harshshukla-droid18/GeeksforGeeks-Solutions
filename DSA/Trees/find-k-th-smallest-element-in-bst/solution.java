
class Solution {
    int count = 0;
    int answer = -1;

    public int kthSmallest(Node root, int k) {
        count = 0;
        answer = -1;

        inorder(root, k);

        return answer;
    }

    private void inorder(Node root, int k) {
        if (root == null || answer != -1) {
            return;
        }

        inorder(root.left, k);

        if (answer != -1) {
            return;
        }

        count++;

        if (count == k) {
            answer = root.data;
            return;
        }

        inorder(root.right, k);
    }
}
