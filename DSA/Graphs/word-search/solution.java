
class Solution {
    public boolean isWordExist(char[][] mat, String word) {
        int n = mat.length;
        int m = mat[0].length;

        boolean[][] visited = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == word.charAt(0)) {
                    if (dfs(mat, word, i, j, 0, visited)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] mat, String word,
                        int i, int j, int index,
                        boolean[][] visited) {

        if (index == word.length()) {
            return true;
        }

        if (i < 0 || j < 0 ||
            i >= mat.length || j >= mat[0].length ||
            visited[i][j] ||
            mat[i][j] != word.charAt(index)) {
            return false;
        }

        visited[i][j] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int d = 0; d < 4; d++) {
            if (dfs(mat, word, i + dx[d], j + dy[d],
                    index + 1, visited)) {
                return true;
            }
        }

        visited[i][j] = false;

        return false;
    }
}
