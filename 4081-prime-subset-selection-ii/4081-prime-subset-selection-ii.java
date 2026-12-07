import java.util.*;

class Solution {
    public List<Integer> maxPrimeSubset(int n, int s) {
        boolean[] composite = new boolean[n + 1];
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (composite[i])
                continue;
            primes.add(i);
            for (long j = (long) i * i; j <= n; j += i)
                composite[(int) j] = true;
        }

        int m = primes.size();
        final int INF = 1_000_000;
        int[][] dp = new int[m + 1][s + 1];
        for (int[] row : dp)
            Arrays.fill(row, INF);
        dp[m][0] = 0;

        for (int i = m - 1; i >= 0; i--) {
            int p = primes.get(i);
            for (int t = 0; t <= s; t++) {
                dp[i][t] = dp[i + 1][t];
                if (t >= p && dp[i + 1][t - p] + 1 < dp[i][t]) {
                    dp[i][t] = dp[i + 1][t - p] + 1;
                }
            }
        }

        int target = 0;
        for (int t = s; t >= 1; t--) {
            if (dp[0][t] < INF) {
                target = t;
                break;
            }
        }

        List<Integer> res = new ArrayList<>();
        if (target == 0)
            return res;

        int T = target, i = 0, c = dp[0][target];
        while (T > 0) {
            for (int j = i; j < m; j++) {
                int p = primes.get(j);
                if (p <= T && dp[j + 1][T - p] == c - 1) {
                    res.add(p);
                    T -= p;
                    c--;
                    i = j + 1;
                    break;
                }
            }
        }
        return res;
    }
}