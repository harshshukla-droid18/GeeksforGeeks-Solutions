class Solution {
    public ArrayList<ArrayList<Integer>> solveQueries(int n, int[][] queries) {
        int[][] diff = new int[n + 1][n + 1];

        // Apply all queries
        for (int[] q : queries) {
            int r1 = q[0];
            int c1 = q[1];
            int r2 = q[2];
            int c2 = q[3];

            diff[r1][c1]++;
            diff[r1][c2 + 1]--;
            diff[r2 + 1][c1]--;
            diff[r2 + 1][c2 + 1]++;
        }

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        // Calculate prefix sum and build result
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                if (i > 0) {
                    diff[i][j] += diff[i - 1][j];
                }

                if (j > 0) {
                    diff[i][j] += diff[i][j - 1];
                }

                if (i > 0 && j > 0) {
                    diff[i][j] -= diff[i - 1][j - 1];
                }

                row.add(diff[i][j]);
            }

            result.add(row);
        }

        return result;
    }
}