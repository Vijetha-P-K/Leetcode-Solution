import java.util.Arrays;

class Solution {
    private int n;
    private int[] score;
    private int[] prereqMask;
    private int[] memo;

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;
        this.prereqMask = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = (1 << n) - 1;
        this.memo = new int[1 << n];
        Arrays.fill(memo, -1);

        return dfs(0, fullMask);
    }

    private int dfs(int mask, int fullMask) {
        if (mask == fullMask) {
            return 0;
        }
        if (memo[mask] != -1) {
            return memo[mask];
        }

        int pos = Integer.bitCount(mask) + 1;
        int best = 0;

        for (int v = 0; v < n; v++) {
            if ((mask & (1 << v)) == 0 && (prereqMask[v] & mask) == prereqMask[v]) {
                int candidate = score[v] * pos + dfs(mask | (1 << v), fullMask);
                if (candidate > best) {
                    best = candidate;
                }
            }
        }

        memo[mask] = best;
        return best;
    }
}