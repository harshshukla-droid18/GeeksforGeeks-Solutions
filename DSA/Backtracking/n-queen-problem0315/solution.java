
import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> nQueen(int n) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        boolean[] col = new boolean[n];
        boolean[] diag1 = new boolean[2 * n];
        boolean[] diag2 = new boolean[2 * n];

        solve(0, n, new ArrayList<>(), result, col, diag1, diag2);

        return result;
    }

    private void solve(int row, int n,
                       ArrayList<Integer> current,
                       ArrayList<ArrayList<Integer>> result,
                       boolean[] col,
                       boolean[] diag1,
                       boolean[] diag2) {

        if (row == n) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int c = 0; c < n; c++) {
            int d1 = row - c + n - 1;
            int d2 = row + c;

            if (col[c] || diag1[d1] || diag2[d2]) {
                continue;
            }

            col[c] = true;
            diag1[d1] = true;
            diag2[d2] = true;

            current.add(c + 1);

            solve(row + 1, n, current, result,
                  col, diag1, diag2);

            current.remove(current.size() - 1);

            col[c] = false;
            diag1[d1] = false;
            diag2[d2] = false;
        }
    }
}
