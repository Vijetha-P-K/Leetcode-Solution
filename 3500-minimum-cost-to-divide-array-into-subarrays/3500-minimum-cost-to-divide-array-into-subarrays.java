class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        long totalCost = preCost[n];
        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            long best = Long.MAX_VALUE / 4;
            for (int j = 0; j < i; j++) {
                long segCost = (preNums[i] + (long) k * (i == n ? 0 : 0)) * (preCost[i] - preCost[j]);
                // Using the suffix-cost reformulation:
                // cost(j..i-1) + k * (totalCost - preCost[j])?
                // Wait: let's keep the exact m-independent transition below.
                best = Math.min(best, dp[j] + preNums[i] * (preCost[i] - preCost[j]) + (long) k * (totalCost - preCost[j]));
            }
            dp[i] = best;
        }

        // Wait: for the final subarray (ending at n), the telescopic k*(totalCost - preCost[j])
        // already sums k * (C[n] - C[s_{t-1}]) for t = 1..m, which equals sum k*t*(C[s_t]-C[s_{t-1}]).
        // Let's double check:
        // For m=1 (no split, j=0): dp[n] = preNums[n]*(preCost[n]-0) + k*(totalCost - 0)
        // Wait—for m=1, i=1 should be (preNums[n] + k*1)*totalCost, NOT + k*totalCost?
        // Actually, for t=1..m: sum_{t=1}^{m} k*t*(C_t - C_{t-1}) = k*m*C_m - k*sum_{t=0}^{m-1} C_t.
        // In the formula above, for each split at j, we added k*(C_n - C_j).
        return dp[n];
    }
}