import java.util.*;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] b = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(b[i], '.');
        }

        boolean[] col = new boolean[n];
        boolean[] d1 = new boolean[2 * n - 1];
        boolean[] d2 = new boolean[2 * n - 1];

        backtrack(0, n, b, col, d1, d2, ans);
        return ans;
    }

    private void backtrack(
            int r,
            int n,
            char[][] b,
            boolean[] col,
            boolean[] d1,
            boolean[] d2,
            List<List<String>> ans) {
        if (r == n) {
            List<String> board = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                board.add(new String(b[i]));
            }
            ans.add(board);
            return;
        }

        for (int j = 0; j < n; j++) {
            int idx1 = r - j + n - 1;
            int idx2 = r + j;

            if (col[j] || d1[idx1] || d2[idx2]) {
                continue;
            }

            b[r][j] = 'Q';
            col[j] = d1[idx1] = d2[idx2] = true;

            backtrack(r + 1, n, b, col, d1, d2, ans);

            b[r][j] = '.';
            col[j] = d1[idx1] = d2[idx2] = false;
        }
    }
}