
class Solution {

    public int numberOfTurns(Node root, int p, int q) {
        java.util.ArrayList<Character> pathP =
            new java.util.ArrayList<>();

        java.util.ArrayList<Character> pathQ =
            new java.util.ArrayList<>();

        if (!findPath(root, p, pathP) ||
            !findPath(root, q, pathQ)) {
            return -1;
        }

        // Find common path prefix (LCA)
        int i = 0;

        while (i < pathP.size() &&
               i < pathQ.size() &&
               pathP.get(i).equals(pathQ.get(i))) {
            i++;
        }

        int turns = 0;
        char previous = '\0';
        boolean first = true;

        // Traverse from p towards LCA
        for (int j = pathP.size() - 1; j >= i; j--) {
            char current = pathP.get(j);

            if (!first && current != previous) {
                turns++;
            }

            previous = current;
            first = false;
        }

        // Traverse from LCA towards q
        for (int j = i; j < pathQ.size(); j++) {
            char current = pathQ.get(j);

            if (!first && current != previous) {
                turns++;
            }

            previous = current;
            first = false;
        }

        return turns == 0 ? -1 : turns;
    }

    private boolean findPath(
        Node root,
        int target,
        java.util.ArrayList<Character> path
    ) {
        if (root == null) {
            return false;
        }

        if (root.data == target) {
            return true;
        }

        path.add('L');

        if (findPath(root.left, target, path)) {
            return true;
        }

        path.remove(path.size() - 1);

        path.add('R');

        if (findPath(root.right, target, path)) {
            return true;
        }

        path.remove(path.size() - 1);

        return false;
    }
}
