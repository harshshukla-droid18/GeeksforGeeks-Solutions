import java.util.*;

class Solution {

    public int countGroups(int[][] mat) {

        int n = mat.length;
        int m = mat[0].length;

        boolean[][] visited = new boolean[n][m];

        int count = 0;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (mat[i][j] == 1 && !visited[i][j]) {

                    Queue<int[]> queue = new LinkedList<>();

                    queue.offer(new int[]{i, j});
                    visited[i][j] = true;

                    boolean touchesBoundary = false;

                    while (!queue.isEmpty()) {

                        int[] current = queue.poll();

                        int r = current[0];
                        int c = current[1];

                        // Check whether group touches boundary
                        if (r == 0 || c == 0 ||
                            r == n - 1 || c == m - 1) {

                            touchesBoundary = true;
                        }

                        // Check four directions
                        for (int d = 0; d < 4; d++) {

                            int nr = r + dr[d];
                            int nc = c + dc[d];

                            if (nr >= 0 && nr < n &&
                                nc >= 0 && nc < m &&
                                mat[nr][nc] == 1 &&
                                !visited[nr][nc]) {

                                visited[nr][nc] = true;
                                queue.offer(new int[]{nr, nc});
                            }
                        }
                    }

                    // Count only enclosed groups
                    if (!touchesBoundary) {
                        count++;
                    }
                }
            }
        }

        return count;
    }
}