
import java.util.*;

class Solution {
    public static Node buildTree(int inorder[], int preorder[]) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        int[] index = {0};

        return build(preorder, 0, inorder.length - 1, map, index);
    }

    private static Node build(int[] preorder, int left, int right,
                              HashMap<Integer, Integer> map,
                              int[] index) {

        if (left > right) {
            return null;
        }

        int value = preorder[index[0]++];
        Node root = new Node(value);

        int mid = map.get(value);

        root.left = build(preorder, left, mid - 1, map, index);
        root.right = build(preorder, mid + 1, right, map, index);

        return root;
    }
}
