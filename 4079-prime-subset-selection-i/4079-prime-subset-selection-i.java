import java.util.*;

class Solution {
    public List<Integer> maxPrimes(int n, int s) {
        boolean[] composite = new boolean[n + 1];
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (composite[i]) continue;
            primes.add(i);
            if ((long) i * i <= n) {
                for (int j = i * i; j <= n; j += i) composite[j] = true;
            }
        }

        int m = primes.size();

        // max count k using the smallest primes
        long sum = 0;
        int k = 0;
        while (k < m && sum + primes.get(k) <= s) {
            sum += primes.get(k);
            k++;
        }
        if (k == 0) return new ArrayList<>();

        // slide a window of size k, keep the last one with sum <= s
        long win = sum;
        int bestStart = 0;
        for (int start = 1; start + k <= m; start++) {
            win += primes.get(start + k - 1) - primes.get(start - 1);
            if (win <= s) bestStart = start;
            else break;
        }

        return new ArrayList<>(primes.subList(bestStart, bestStart + k));
    }
}