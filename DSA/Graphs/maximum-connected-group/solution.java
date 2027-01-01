class Solution {
    public int maxConnection(int[][] grid) {
        int n = grid.length;

        int[][] id = new int[n][n];
        int[] size = new int[n * n + 2];

        int componentId = 2;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        // Step 1: Find and label connected components of 1s
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && id[i][j] == 0) {
                    int count = dfs(grid, id, i, j, componentId, n);
                    size[componentId] = count;
                    componentId++;
                }
            }
        }

        int answer = 0;

        // Step 2: Check existing connected components
        for (int i = 2; i < componentId; i++) {
            answer = Math.max(answer, size[i]);
        }

        // Step 3: Try changing every 0 into 1
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    int total = 1;
                    int[] seen = new int[4];
                    int seenCount = 0;

                    for (int d = 0; d < 4; d++) {
                        int r = i + dr[d];
                        int c = j + dc[d];

                        if (r >= 0 && r < n && c >= 0 && c < n) {
                            int currentId = id[r][c];

                            if (currentId > 1) {
                                boolean duplicate = false;

                                for (int k = 0; k < seenCount; k++) {
                                    if (seen[k] == currentId) {
                                        duplicate = true;
                                        break;
                                    }
                                }

                                if (!duplicate) {
                                    total += size[currentId];
                                    seen[seenCount++] = currentId;
                                }
                            }
                        }
                    }

                    answer = Math.max(answer, total);
                }
            }
        }

        return answer;
    }

    private int dfs(int[][] grid, int[][] id, int r, int c,
                    int componentId, int n) {

        id[r][c] = componentId;

        int count = 1;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int d = 0; d < 4; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];

            if (nr >= 0 && nr < n &&
                nc >= 0 && nc < n &&
                grid[nr][nc] == 1 &&
                id[nr][nc] == 0) {

                count += dfs(grid, id, nr, nc, componentId, n);
            }
        }

        return count;
    }
}