
class Solution {

    Node head = null;
    Node prev = null;

    public Node treeToDLL(Node root) {

        head = null;
        prev = null;

        convert(root);

        return head;
    }

    private void convert(Node root) {

        if (root == null) {
            return;
        }

        // Inorder: Left
        convert(root.left);

        // Process current node
        if (prev == null) {
            head = root;
        } else {
            prev.right = root;
            root.left = prev;
        }

        prev = root;

        // Inorder: Right
        convert(root.right);
    }
}
