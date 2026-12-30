
import java.util.*;

class Solution {
    public ArrayList<Integer> inOrder(Node root) {
        ArrayList<Integer> result = new ArrayList<>();

        inorderTraversal(root, result);

        return result;
    }

    private void inorderTraversal(Node root, ArrayList<Integer> result) {
        if (root == null) {
            return;
        }

        inorderTraversal(root.left, result);

        result.add(root.data);

        inorderTraversal(root.right, result);
    }
}
