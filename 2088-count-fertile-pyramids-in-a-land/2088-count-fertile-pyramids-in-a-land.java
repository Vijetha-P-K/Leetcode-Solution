class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Regular pyramids (apex at top, expanding downward)
        int[][] pyr = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == m - 1 || c == 0 || c == n - 1) {
                        pyr[r][c] = 1;
                    } else {
                        int minBelow = Math.min(
                            pyr[r + 1][c],
                            Math.min(pyr[r + 1][c - 1], pyr[r + 1][c + 1])
                        );
                        pyr[r][c] = 1 + minBelow;
                    }
                    total += pyr[r][c] - 1;
                }
            }
        }

        // 2. Inverse pyramids (apex at bottom, expanding upward)
        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == 0 || c == 0 || c == n - 1) {
                        inv[r][c] = 1;
                    } else {
                        int minAbove = Math.min(
                            inv[r - 1][c],
                            Math.min(inv[r - 1][c - 1], inv[r - 1][c + 1])
                        );
                        inv[r][c] = 1 + minAbove;
                    }
                    total += inv[r][c] - 1;
                }
            }
        }

        return total;
    }
}